package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745030T4g extends C0T5U {
    public InterfaceC744940T3x LIZLLL;

    @Override // X.C0T5U
    public final void LJI(C0T4Y fields, Object nodeTag, Object obj, int i) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
    }

    public C745030T4g() {
        super((Object) null, 3);
    }

    @Override // X.C0T5U
    public final void LIZ(C0T4Y fields) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(fields, "fields");
        try {
            InterfaceC744940T3x interfaceC744940T3x = this.LIZLLL;
            if (interfaceC744940T3x != null) {
                fields.LIZLLL("content_type", interfaceC744940T3x.getContentType());
                Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = interfaceC744940T3x.LJJIIJZLJL();
                int iIntValue = tripleLJJIIJZLJL.getFirst().intValue();
                int iIntValue2 = tripleLJJIIJZLJL.getSecond().intValue();
                int i = 1;
                if (iIntValue + iIntValue2 <= 1) {
                    i = 0;
                }
                fields.LIZ(i, "is_multi_content");
                fields.LIZ(iIntValue, "video_cnt");
                strLIZ = fields.LIZ(iIntValue2, "pic_cnt");
            } else {
                strLIZ = null;
            }
            Result.m1866constructorimpl(strLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.nor.ima46", "acomfie1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        CreationData creationData;
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            Iterator<T> it = args.LIZ.iterator();
            while (true) {
                creationData = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0T41) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof C0T41)) {
                next = null;
            }
            C0T41 c0t41 = (C0T41) next;
            if (c0t41 != null) {
                videoPublishEditModel = c0t41.LIZ;
            } else {
                videoPublishEditModel = null;
            }
            Iterator<T> it2 = args.LIZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C744950T3y) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C744950T3y)) {
                next2 = null;
            }
            C744950T3y c744950T3y = (C744950T3y) next2;
            if (c744950T3y != null) {
                creationData = c744950T3y.LIZ;
            }
            this.LIZLLL = new C0TEP(videoPublishEditModel, creationData).LIZ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.nor.ima46", "ost", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
