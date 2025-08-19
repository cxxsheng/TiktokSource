package Y;

import X.AbstractC21596919Xg;
import X.C15B2;
import X.C15B3;
import X.C15CG;
import X.C20521815Bt;
import X.C21596819Xf;
import X.C21598819Xz;
import X.InterfaceC20522215Bx;
import android.content.Context;
import android.graphics.RectF;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AOSubscribeS200S0300000_42 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.15Bw] */
    public static final void subscribe$0(AOSubscribeS200S0300000_42 aOSubscribeS200S0300000_42, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            final InterfaceC20522215Bx draft = (InterfaceC20522215Bx) aOSubscribeS200S0300000_42.l0;
            Intrinsics.checkNotNullParameter(draft, "draft");
            C20521815Bt c20521815BtLIZ = new Object(draft) { // from class: X.15Bw
                public static final /* synthetic */ int LIZIZ = 0;
                public final InterfaceC20522215Bx LIZ;

                public final C20521815Bt LIZ() {
                    C20521815Bt c20521815Bt = new C20521815Bt();
                    String videoPath = this.LIZ.getVideoPath();
                    if (videoPath != null) {
                        c20521815Bt.LIZJ = videoPath;
                        c20521815Bt.LIZ = this.LIZ.getAnchor();
                        c20521815Bt.LIZIZ = 2;
                        c20521815Bt.LJ = new RectF();
                        c20521815Bt.LJFF = this.LIZ.getRoom();
                        c20521815Bt.LJI = true;
                        c20521815Bt.LJII = this.LIZ.getStartTime();
                        c20521815Bt.LJIIIIZZ = this.LIZ.getEndTime();
                        c20521815Bt.LJIIJ = 4;
                        c20521815Bt.LIZLLL = 360000;
                        String json = SerializeUtilKt.toJson(this.LIZ.LIZJ());
                        if (json == null && (json = SerializeUtilKt.toJson(new Object())) == null) {
                            "Required value was null.".toString();
                            throw new IllegalStateException("Required value was null.");
                        }
                        c20521815Bt.LJIIL = json;
                        String strLIZ = this.LIZ.LIZ();
                        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                        c20521815Bt.LJIILIIL = strLIZ;
                        String title = this.LIZ.getTitle();
                        Intrinsics.checkNotNullParameter(title, "<set-?>");
                        c20521815Bt.LJIILJJIL = title;
                        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", this.LIZ.LIZIZ().LIZ()), TuplesKt.to("draft_item_id", this.LIZ.getVideoId()), TuplesKt.to("draft_from_source", "live_replay"), TuplesKt.to("is_ecom", this.LIZ.LIZIZ().LJI()), TuplesKt.to("room_id", this.LIZ.getRoomId()), TuplesKt.to("enter_from", this.LIZ.LIZIZ().LJFF()), TuplesKt.to("shoot_way", "live_replay"), TuplesKt.to("content_type", "live_replay"), TuplesKt.to("content_source", "live_replay_draft"));
                        Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
                        c20521815Bt.LJIILL = mapMapOf;
                        return c20521815Bt;
                    }
                    "Required value was null.".toString();
                    throw new IllegalStateException("Required value was null.");
                }

                {
                    this.LIZ = draft;
                }
            }.LIZ();
            IHostBusiness iHostBusiness = ((C15CG) aOSubscribeS200S0300000_42.l1).LIZ;
            Intrinsics.checkNotNull(iHostBusiness);
            iHostBusiness.publishVideo((Context) aOSubscribeS200S0300000_42.l2, c20521815BtLIZ, new C15B3() { // from class: X.0G3z
                @Override // X.C15B3
                public final void LIZ() {
                    emitter.onError(new Throwable("草稿保存失败"));
                }

                @Override // X.C15B3
                public final void onDraftSaveSuccess() {
                    emitter.onNext(100);
                    emitter.onComplete();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.dr.RxSaveDraftApi$save$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    public static final void subscribe$1(AOSubscribeS200S0300000_42 aOSubscribeS200S0300000_42, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            C20521815Bt c20521815Bt = new C20521815Bt();
            String videoPath = ((InterfaceC20522215Bx) aOSubscribeS200S0300000_42.l2).getVideoPath();
            if (videoPath != null) {
                c20521815Bt.LIZJ = videoPath;
                c20521815Bt.LIZLLL = 360000;
                IHostBusiness iHostBusiness = ((C15CG) aOSubscribeS200S0300000_42.l0).LIZ;
                Intrinsics.checkNotNull(iHostBusiness);
                iHostBusiness.checkImportVideo((Context) aOSubscribeS200S0300000_42.l1, c20521815Bt, new C15B2() { // from class: X.0Ev0
                    @Override // X.C15B2
                    public final void LIZ() {
                        emitter.onNext(100);
                        emitter.onComplete();
                    }

                    @Override // X.C15B2
                    public final void LIZIZ(int i, String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check file fail, code:");
                        sb.append(i);
                        sb.append(", msg:");
                        sb.append(errorMsg);
                        emitter.onError(new Throwable(StringBuilderCache.release(sb)));
                    }
                });
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.dr.RxSaveDraftApi$verify$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    public static final void subscribe$2(AOSubscribeS200S0300000_42 aOSubscribeS200S0300000_42, ObservableEmitter observableEmitter) {
        FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) aOSubscribeS200S0300000_42.l0;
        AbstractC21596919Xg abstractC21596919Xg = (AbstractC21596919Xg) aOSubscribeS200S0300000_42.l1;
        Aweme aweme = (Aweme) aOSubscribeS200S0300000_42.l2;
        feedAnchorLayout.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("binded aweme anchorType:");
        sb.append(abstractC21596919Xg);
        sb.append("aid:");
        sb.append(aweme.getAid());
        ALog.d("FeedAnchorLayout", StringBuilderCache.release(sb));
        boolean z = true;
        if (abstractC21596919Xg != C21598819Xz.c) {
            AbstractC21596919Xg abstractC21596919Xg2 = feedAnchorLayout.k;
            if (abstractC21596919Xg2 == null || abstractC21596919Xg2 != abstractC21596919Xg) {
                z = false;
            }
            feedAnchorLayout.l = z;
            feedAnchorLayout.k = abstractC21596919Xg;
            aweme.setAnchorType(abstractC21596919Xg.a);
            observableEmitter.onNext(aweme);
            return;
        }
        AbstractC21596919Xg abstractC21596919XgLIZ = C21596819Xf.LIZ(feedAnchorLayout.getContext(), feedAnchorLayout.d, feedAnchorLayout.e, feedAnchorLayout.h);
        AbstractC21596919Xg abstractC21596919Xg3 = feedAnchorLayout.k;
        if (abstractC21596919Xg3 == null || abstractC21596919Xg3 != abstractC21596919XgLIZ) {
            z = false;
        }
        feedAnchorLayout.l = z;
        feedAnchorLayout.k = abstractC21596919XgLIZ;
        aweme.setAnchorType(abstractC21596919XgLIZ.a);
        observableEmitter.onNext(aweme);
    }

    public AOSubscribeS200S0300000_42(FeedAnchorLayout feedAnchorLayout, AbstractC21596919Xg abstractC21596919Xg, Aweme aweme, int i) {
        this.$t = i;
        this.l0 = feedAnchorLayout;
        this.l1 = abstractC21596919Xg;
        this.l2 = aweme;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AOSubscribeS200S0300000_42(android.content.Context r2, X.C16K7 r3, X.C15CG r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.l0 = r4
            r0.l1 = r2
            r0.l2 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS200S0300000_42.<init>(android.content.Context, X.16K7, X.15CG, int):void");
    }
}
