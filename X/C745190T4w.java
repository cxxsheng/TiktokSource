package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745190T4w extends C0T5U {
    public C0T5N LIZLLL;
    public PublishModel LJ;

    @Override // X.C0T5U
    public final void LJI(C0T4Y fields, Object nodeTag, Object obj, int i) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
    }

    public C745190T4w() {
        super((Object) null, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    @Override // X.C0T5U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C0T4Y r4) {
        /*
            r3 = this;
            java.lang.String r0 = "fields"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0T5N r0 = r3.LIZLLL
            r2 = 0
            if (r0 != 0) goto L10
            java.lang.String r0 = "clickPublishWaiter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L10:
            boolean r1 = r0.LIZ
            java.lang.String r0 = "click_publish"
            r4.LJ(r0, r1)
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r3.LJ
            java.lang.String r1 = "publishModel"
            if (r0 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L21:
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r0.getEditModel()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r3.LJ
            if (r0 != 0) goto L4c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L30:
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r1 = r2.getEditModel()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r1
            boolean r0 = X.C0TKQ.LIZ(r1)
            if (r0 == 0) goto L4e
            r0 = 1
        L42:
            java.lang.String r1 = X.C744960T3z.LIZ(r0)
            java.lang.String r0 = "is_disk_resume_upload"
            r4.LIZLLL(r0, r1)
            return
        L4c:
            r2 = r0
            goto L30
        L4e:
            r0 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C745190T4w.LIZ(X.0T4Y):void");
    }

    public static void LJII(C0T4Y c0t4y, AbstractC745160T4t abstractC745160T4t) {
        if (abstractC745160T4t instanceof C745180T4v) {
            C745180T4v c745180T4v = (C745180T4v) abstractC745160T4t;
            Object obj = c745180T4v.LIZ;
            if (obj instanceof C745200T4x) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.scheduler.CancelInfo");
                c0t4y.LIZLLL("cancel_type", ((C745200T4x) obj).LIZ);
                Object obj2 = c745180T4v.LIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.scheduler.CancelInfo");
                c0t4y.LIZLLL("cancel_detail", ((C745200T4x) obj2).LIZIZ);
                return;
            }
            c0t4y.LIZLLL("cancel_type", "cancel_cause_parsing_error");
        }
    }

    @Override // X.C0T5U
    public final void LIZIZ(C0T4Y fields, Object nodeTag, AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        LJII(fields, cause);
    }

    @Override // X.C0T5U
    public final void LIZJ(C0T4Y fields, Object nodeTag, AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        LJII(fields, cause);
    }

    @Override // X.C0T5U
    public final void LIZLLL(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
        PublishModel publishModel = this.LJ;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        fields.LJ("is_next_auto_retry", AutoRetryController.LJ(publishModel.getCreationId()));
    }

    @Override // X.C0T5U
    public final void LJ(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
        PublishModel publishModel = this.LJ;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        fields.LJ("is_next_auto_retry", AutoRetryController.LJ(publishModel.getCreationId()));
    }

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof PublishModel) {
                if (next != null) {
                    this.LJ = (PublishModel) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0T5N) {
                            if (next2 != null) {
                                this.LIZLLL = (C0T5N) next2;
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }
}
