package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.ugc.aweme.AwemeDraftModel;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750810TQm {
    public final AwemeDraft LIZ;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r78, boolean r79) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C750810TQm.LIZ(boolean, boolean):void");
    }

    public C750810TQm(String extra, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        this.LIZ = awemeDraft;
        awemeDraft.LLLI((AwemeDraftModel) GsonProtectorUtils.fromJson(C2317371Fga.LJJIII.LJJLIIIJLJLI().getGson(), extra, AwemeDraftModel.class));
        if (awemeDraft.LJJJJI() == null) {
            awemeDraft.LLLIL(new C750150TNy(0, 3, UUID.randomUUID().toString(), "", 0, false, false, 0, 0, null, null, false, "original", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, 0, null, false, 0, null, null, null, null, null, null, false, false, "720*1280", null, null, null, 0, 0, 0, 0, 0, null, 0, null, null, -1, null, null, null, null, false, null, null, null, null, null, 0, 0, -1.0f, "", 0, false, true, null, false, null, null, null, null, null, null, true, 0, null, null, false, null, null, null, null, false, false, false, false, null, null, null, false, null, null, null, 0, false, -1, null, null, -1, null, false, false, null, null, null, 0, 0, null, null, false, 0, null, false, false, null, null, null, 0, 0, null, false, null, new C708660RkD("", "", 0, 0, "", 0, ""), null, 0, 0L, -1.0f, null, null, null, null, null, null, null, -1, false, null, -1, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, DraftSaveFrom.UNKNOWN.getUniqueCode(), false, false, null, null, null, null, null, null, null, null, null, null, false, null, null));
        }
    }
}
