package X;

import Y.ACallableS415S0100000_28;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0kI9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317940kI9 {
    public final C1316920kGV LIZ;
    public volatile Future<List<Aweme>> LIZIZ;
    public final AtomicInteger LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        AntiAddictionNoticeExperimentHolder.LIZ.getClass();
        if (((Boolean) AntiAddictionNoticeExperimentHolder.LIZJ.getValue()).booleanValue() || this.LIZIZ != null) {
            return;
        }
        if (this.LIZJ.getAndDecrement() <= 0) {
            if (SystemClock.uptimeMillis() - this.LIZLLL > 12000000) {
                if (this.LIZ.LIZ() || C1317910kI6.LIZIZ() == null) {
                    this.LIZJ.set(5);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        Platform.LIZ.getClass();
        this.LIZLLL = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeConfigUpdateHelper >>> preload, remain retry times: ");
        sb.append(this.LIZJ.get());
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        this.LIZIZ = ThreadPoolHelper.getIOExecutor().submit(new ACallableS415S0100000_28(this, 1));
    }

    public C1317940kI9(C1316920kGV cachesManager) {
        Intrinsics.checkNotNullParameter(cachesManager, "cachesManager");
        this.LIZ = cachesManager;
        this.LIZJ = new AtomicInteger(5);
    }

    public static AddictionMaskStructList LIZIZ(AddictionMaskStructList addictionMaskStructList, int i, Random random) {
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(addictionMaskStructList);
        if (mutableSet != null && !mutableSet.isEmpty()) {
            AddictionMaskStructList addictionMaskStructList2 = new AddictionMaskStructList();
            for (int i2 = 0; i2 < i; i2++) {
                Object objRandomOrNull = CollectionsKt___CollectionsKt.randomOrNull(mutableSet, random);
                if (objRandomOrNull != null) {
                    mutableSet.remove(objRandomOrNull);
                    addictionMaskStructList2.add(objRandomOrNull);
                }
            }
            return addictionMaskStructList2;
        }
        return new AddictionMaskStructList();
    }
}
