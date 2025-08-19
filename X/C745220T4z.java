package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.utils.PublishSafeNoticeUtils;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745220T4z extends C0T6T {
    public C0T50 LJ;
    public C0T41 LJFF;
    public C744950T3y LJI;
    public C0T40 LJII;
    public volatile boolean LJIIIIZZ;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
    }

    public C745220T4z() {
        super(null, null, 3);
    }

    @Override // X.C0T6T, X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        PublishModel publishModel;
        CreationData creationData;
        C0T40 c0t40;
        C745150T4s c745150T4s;
        C0T40 c0t402;
        C745150T4s c745150T4s2;
        C0T40 c0t403;
        VideoPublishEditModel videoPublishEditModel;
        PublishSafeModel publishSafeModel;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event);
        try {
            C0T50 c0t50 = this.LJ;
            PublishSafeModel publishSafeModel2 = null;
            if (c0t50 != null) {
                publishModel = c0t50.LIZ;
            } else {
                publishModel = null;
            }
            C0T41 c0t41 = this.LJFF;
            if (c0t41 != null && (videoPublishEditModel = c0t41.LIZ) != null && (publishSafeModel = videoPublishEditModel.getPublishSafeModel()) != null) {
                publishSafeModel2 = publishSafeModel;
            } else {
                C744950T3y c744950T3y = this.LJI;
                if (c744950T3y != null && (creationData = c744950T3y.LIZ) != null) {
                    publishSafeModel2 = creationData.getPublishSafeModel();
                }
            }
            Object obj = event.LIZ;
            if ((obj != PublishNodeTag.UPLOAD || ((c0t403 = this.LJII) != null && c0t403.LIZ)) && ((obj != PublishNodeTag.PARALLEL_UPLOAD_NEW_ARCH || (c0t402 = this.LJII) == null || !c0t402.LIZ || (c745150T4s2 = c0t402.LIZJ) == null || c745150T4s2.LIZJ) && ((obj != PublishNodeTag.SERIAL_UPLOAD_NEW_ARCH || (c0t40 = this.LJII) == null || !c0t40.LIZ || (c745150T4s = c0t40.LIZJ) == null || !c745150T4s.LIZJ) && obj != PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK && obj != PublishNodeTag.PRE_UPLOAD_VIDEO_UPLOAD_TASK && obj != PublishNodeTag.PRE_UPLOAD_LOW_VERSION_UPLOAD_TASK && obj != PublishNodeTag.NORMAL_IMAGE_UPLOAD_TASK && obj != PublishNodeTag.NORMAL_VIDEO_UPLOAD_TASK && obj != PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK))) {
                if (obj == PublishNodeTag.CREATE_AWEME) {
                    if (event instanceof C0T6X) {
                        if (publishSafeModel2 != null) {
                            publishSafeModel2.setPublishTaskCreateAwemeStartTime(Long.valueOf(System.currentTimeMillis()));
                        }
                        if (publishModel != null) {
                            PublishSafeNoticeUtils.LIZ(publishModel);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((Intrinsics.areEqual(obj, "PUBLISH") || Intrinsics.areEqual(event.LIZ, "TEEN_PUBLISH") || Intrinsics.areEqual(event.LIZ, "XiGuaPublishTag") || Intrinsics.areEqual(event.LIZ, "InfiniSingleVideoPublisher") || Intrinsics.areEqual(event.LIZ, "MixedMaterialsPublisher")) && (event instanceof C0T6V) && publishSafeModel2 != null) {
                    publishSafeModel2.setPublishTaskFinishTime(Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            if ((event instanceof C0T6V) && !this.LJIIIIZZ && !((C0T6V) event).LJ) {
                this.LJIIIIZZ = true;
                if (publishSafeModel2 != null) {
                    publishSafeModel2.setPublishTaskUploadFinishTime(Long.valueOf(System.currentTimeMillis()));
                }
                if (publishModel != null) {
                    PublishSafeNoticeUtils.LIZJ(publishModel);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.nor.pub58", "oe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T50)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T50)) {
            next = null;
        }
        this.LJ = (C0T50) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0T41)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0T41)) {
            next2 = null;
        }
        this.LJFF = (C0T41) next2;
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof C744950T3y)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C744950T3y)) {
            next3 = null;
        }
        this.LJI = (C744950T3y) next3;
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof C0T40)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof C0T40) {
            obj = next4;
        }
        this.LJII = (C0T40) obj;
    }
}
