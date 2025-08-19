package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0kZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328980kZx {
    public static final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public static final LinkedList<String> LIZIZ = new LinkedList<>();

    public static void LIZJ(String str) {
        if (str != null && str.length() != 0) {
            LinkedList<String> linkedList = LIZIZ;
            linkedList.remove(str);
            linkedList.add(str);
            while (true) {
                LinkedList<String> linkedList2 = LIZIZ;
                if (linkedList2.size() > 100) {
                    linkedList2.removeFirst();
                } else {
                    return;
                }
            }
        }
    }

    public static final boolean LIZ(Challenge challenge) {
        Intrinsics.checkNotNullParameter(challenge, "<this>");
        if (challenge.isCommerce() || challenge.isCommerceAndValid()) {
            return true;
        }
        String schema = challenge.getSchema();
        if (schema != null && schema.length() != 0) {
            String queryParameter = Uri.parse(challenge.getSchema()).getQueryParameter("is_commerce");
            if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) || StringsKt__StringsJVMKt.equals("true", queryParameter, true)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        int readHoldCount;
        int i = 0;
        if (str != null && str.length() != 0) {
            ReentrantReadWriteLock reentrantReadWriteLock = LIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                LIZJ(str);
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
    }
}
