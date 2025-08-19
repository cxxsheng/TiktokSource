package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662640tG7 extends AbstractC1662360tFf {
    public final CommonHorizonParams A;
    public final C1662890tGW w;
    public final InterfaceC1662690tGC x;
    public final C1662030tF8 y;
    public C1664660tJN z;

    @Override // X.AbstractC1662370tFg, X.InterfaceC1661290tDw
    public final void setMute(boolean z) {
    }

    @Override // X.AbstractC1662360tFf
    public final long LJJIIZ() {
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            return interfaceC1662690tGC.duration();
        }
        return C014U.LIZ();
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJIJI() {
        C1664660tJN c1664660tJN = this.z;
        if (c1664660tJN != null) {
            c1664660tJN.LJJ(false);
        }
        LJJIJIL("realPause");
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            interfaceC1662690tGC.pause();
        }
        return new C1660930tDM(true, "livePhotoPlayer realPause");
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJIFFI() {
        C1664660tJN c1664660tJN = this.z;
        if (c1664660tJN != null) {
            c1664660tJN.start(false);
        }
        LJJIJIL("realResume");
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            interfaceC1662690tGC.resume();
        }
        return new C1660930tDM(true, "livePhotoPlayer realResume ");
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJIII() {
        C1664600tJH c1664600tJHLJIIZILJ;
        C1664660tJN c1664660tJN = this.z;
        if (c1664660tJN != null) {
            c1664660tJN.LJJ(false);
        }
        C1664660tJN c1664660tJN2 = this.z;
        if (c1664660tJN2 != null && (c1664600tJHLJIIZILJ = c1664660tJN2.LJIIZILJ()) != null) {
            c1664600tJHLJIIZILJ.LJFF(0);
        }
        LJJIJIL("realStop");
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            interfaceC1662690tGC.stop();
        }
        return new C1660930tDM(true, "livePhotoPlayer realStop");
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        LJJIJIL("onViewHolderSelected");
        super.onViewHolderSelected(i);
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        LJJIJIL("unBind");
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            interfaceC1662690tGC.unbind();
        }
        C1664660tJN c1664660tJN = this.z;
        if (c1664660tJN != null) {
            c1664660tJN.unbind();
        }
    }

    @Override // X.InterfaceC1660870tDG
    public final void seek(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek in card player ");
        sb.append(f);
        LJJIJIL(StringBuilderCache.release(sb));
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC == null) {
            return;
        }
        if (!interfaceC1662690tGC.isPlaying() && !interfaceC1662690tGC.isPaused()) {
            this.y.s = (int) ((interfaceC1662690tGC.duration() * f) / 100);
        } else {
            interfaceC1662690tGC.seek(f);
        }
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJII(HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1664660tJN c1664660tJN = this.z;
        if (c1664660tJN != null) {
            c1664660tJN.start(true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realStart, initPause=");
        sb.append(this.y.r);
        LJJIJIL(StringBuilderCache.release(sb));
        C1662030tF8 c1662030tF8 = this.y;
        if (c1662030tF8.r) {
            c1662030tF8.r = false;
            return new C1660930tDM(false, "initVideoWithPause");
        }
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            interfaceC1662690tGC.LIZ(c1662030tF8.s);
        }
        return new C1660930tDM(true, "real start bind");
    }

    public final void LJJIJIL(String str) {
        String aid;
        Integer numValueOf;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card aid=");
        Aweme aweme = this.A.getAweme();
        String sourceId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" player=");
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != null) {
            numValueOf = Integer.valueOf(interfaceC1662690tGC.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" source=");
        InterfaceC1662690tGC interfaceC1662690tGC2 = this.x;
        if (interfaceC1662690tGC2 != null) {
            sourceId = interfaceC1662690tGC2.getSourceId();
        }
        sb.append(sourceId);
        sb.append(", ");
        sb.append(str);
        c1664120tIV.LIZJ("LivePhoto", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ(i, (HorizonStruct) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tGF] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0tGD] */
    @Override // X.AbstractC1662360tFf
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, HorizonStruct data) {
        HorizonItemViewModel horizonItemViewModel;
        C1664660tJN c1664660tJN;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(i, data);
        CommonHorizonParams commonHorizonParams = this.A;
        if (this.z == null) {
            View view = this.o;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ICommonHorizonView commonHorizonView = commonHorizonParams.getCommonHorizonView();
            Intrinsics.checkNotNull(commonHorizonView);
            this.z = new C1664660tJN((ViewGroup) view, commonHorizonParams, commonHorizonView, commonHorizonParams.LIZIZ().LJJJ);
        }
        CommonHorizonModel commonHorizonModel = commonHorizonParams.LJIJ;
        if (commonHorizonModel != null && (c1664660tJN = this.z) != null) {
            c1664660tJN.bind(commonHorizonModel);
        }
        InterfaceC1662690tGC interfaceC1662690tGC = this.x;
        if (interfaceC1662690tGC != 0) {
            interfaceC1662690tGC.LIZIZ(new InterfaceC20181013r3() { // from class: X.0tGF
                @Override // X.InterfaceC20181013r3
                public final void LLILZIL() {
                }

                @Override // X.InterfaceC20181013r3
                public final void onBufferedPercent(String str, long j, int i2) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onBufferedTimeMs(String str, long j) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onBuffering(String str, boolean z) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onCompleteLoaded(String str, boolean z) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onDecoderBuffering(String str, boolean z) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPausePlay(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayCompleted(String str, int i2) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayCompletedFirstTime(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayFailed(String str, MediaError mediaError) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayPause(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayPrepare(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayProgressChange(String str, long j, long j2) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayRelease(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayStop(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayStop(String str, JSONObject jSONObject) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlaying(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPreRenderReady(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPreparePlay(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onResumePlay(String str) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onRetryOnError(String str, MediaError mediaError) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onSeekEnd(String str, boolean z) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onSeekStart(String str, int i2, float f) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onVideoSizeChanged(String str, int i2, int i3) {
                }

                @Override // X.InterfaceC20181013r3
                public final void onPlayCompleted(String str) {
                    C1664660tJN c1664660tJN2 = this.a.z;
                    if (c1664660tJN2 != null && !c1664660tJN2.G) {
                        c1664660tJN2.G = true;
                        c1664660tJN2.LJIJJLI(false);
                    }
                }

                @Override // X.InterfaceC20181013r3
                public void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                    C1036660cyT.onPlayerInternalEvent(this, str, i2, jSONObject);
                }
            });
        }
        LJJIJIL("onBind");
        InterfaceC1660950tDO interfaceC1660950tDO = this.w.LIZLLL.LJIIJ;
        if (interfaceC1660950tDO != null && (horizonItemViewModel = interfaceC1660950tDO.getHorizonItemViewModel()) != null) {
            horizonItemViewModel.e.LIZJ(this.w.LIZJ, new C866703Kc(new ALambdaS917S0100000_33(this, 26)));
        }
        InterfaceC1662690tGC interfaceC1662690tGC2 = this.x;
        if (interfaceC1662690tGC2 != 0) {
            final CommonHorizonStruct commonHorizonStruct = (CommonHorizonStruct) data;
            interfaceC1662690tGC2.LIZJ(new InterfaceC1663670tHm(commonHorizonStruct) { // from class: X.0tGD
                public final CommonHorizonStruct LIZ;

                @Override // X.InterfaceC1663670tHm
                public final Object getImageModel() {
                    Object obj;
                    C1662330tFc photoModel = this.LIZ.getPhotoModel();
                    if (photoModel == null || (obj = photoModel.LIZ) == null) {
                        return "";
                    }
                    return obj;
                }

                @Override // X.InterfaceC1663670tHm
                public final InterfaceC20076613aD getVideoModel() {
                    Lazy lazy = HorizonModelHelper.LIZ;
                    return HorizonModelHelper.LJ(this.LIZ);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [X.0tGI] */
                @Override // X.InterfaceC1663670tHm
                public final C1662750tGI LIZ() {
                    final boolean z = true;
                    if (this.LIZ.getUrlStruct().livePhotoType != 1) {
                        z = false;
                    }
                    return new AbstractC1662760tGJ(z) { // from class: X.0tGI
                    };
                }

                {
                    Intrinsics.checkNotNullParameter(commonHorizonStruct, "horizonStruct");
                    this.LIZ = commonHorizonStruct;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1662640tG7(X.C1662890tGW r8, com.bytedance.android.horizon.livephoto.LivePhotoPlayer r9) {
        /*
            r7 = this;
            java.lang.String r0 = "vhContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = 1000(0x3e8, double:4.94E-321)
            r7.<init>(r8, r0)
            r7.w = r8
            r7.x = r9
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r8.LIZLLL
            com.bytedance.android.horizon.api.IHorizonView r2 = r0.LJIIIZ
            if (r2 == 0) goto L82
            com.bytedance.android.horizon.base.model.HorizonParams r6 = r7.f3593m
            java.lang.Class<X.0tF8> r4 = X.C1662030tF8.class
            r5 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            r0.<init>()     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = r4.getName()     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r2.getUniqueKey()     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L62
            X.0BRW r2 = new X.0BRW     // Catch: java.lang.Throwable -> L62
            r2.<init>()     // Catch: java.lang.Throwable -> L62
            androidx.lifecycle.LifecycleOwner r1 = r6.LIZ     // Catch: java.lang.Throwable -> L62
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment     // Catch: java.lang.Throwable -> L62
            if (r0 != 0) goto L3b
            r1 = r5
        L3b:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L49
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r1, r2)     // Catch: java.lang.Throwable -> L62
            androidx.lifecycle.ViewModel r1 = r0.get(r3, r4)     // Catch: java.lang.Throwable -> L62
            if (r1 != 0) goto L5c
        L49:
            androidx.lifecycle.LifecycleOwner r1 = r6.LIZ     // Catch: java.lang.Throwable -> L62
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity     // Catch: java.lang.Throwable -> L62
            if (r0 != 0) goto L50
            r1 = r5
        L50:
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L60
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r1, r2)     // Catch: java.lang.Throwable -> L62
            androidx.lifecycle.ViewModel r1 = r0.get(r3, r4)     // Catch: java.lang.Throwable -> L62
        L5c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L62
            goto L75
        L60:
            r1 = r5
            goto L5c
        L62:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.hor.f.liv219.LivePhotoCardPlayer"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L75:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L7c
            r5 = r1
        L7c:
            androidx.lifecycle.ViewModel r5 = (androidx.lifecycle.ViewModel) r5
            X.0tF8 r5 = (X.C1662030tF8) r5
            if (r5 != 0) goto L87
        L82:
            X.0tF8 r5 = new X.0tF8
            r5.<init>()
        L87:
            r7.y = r5
            com.bytedance.android.horizon.base.model.HorizonParams r1 = r7.f3593m
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r1 = (com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams) r1
            r7.A = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1662640tG7.<init>(X.0tGW, com.bytedance.android.horizon.livephoto.LivePhotoPlayer):void");
    }
}
