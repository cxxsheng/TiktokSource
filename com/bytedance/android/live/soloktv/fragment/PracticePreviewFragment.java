package com.bytedance.android.live.soloktv.fragment;

import X.C307640Bux;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653490PdQ;
import X.C653580PdZ;
import X.C653880Pe3;
import X.C653900Pe5;
import X.C658210Pl2;
import X.C659810Pnc;
import X.C659820Pnd;
import X.C659830Pne;
import X.C660160PoB;
import X.C660170PoC;
import X.C660330PoS;
import X.InterfaceC1162704Zy;
import X.InterfaceC660600Pot;
import Y.ACListenerS52S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.view.PreviewProgressView;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class PracticePreviewFragment extends BaseSoloKtvFragment implements TextureView.SurfaceTextureListener, InterfaceC660600Pot {
    public SoloKtvEditViewModel d;
    public TextureView e;
    public PreviewProgressView f;
    public SurfaceTexture g;
    public ImageView h;
    public boolean j;

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/fragment/PracticePreviewFragment";
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PracticePreviewFragment";
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // X.InterfaceC660600Pot
    public final Bitmap vC() {
        TextureView textureView = this.e;
        if (textureView != null) {
            return textureView.getBitmap();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        SoloKtvEditViewModel soloKtvEditViewModel;
        super.onResume();
        if (this.j && (soloKtvEditViewModel = this.d) != null) {
            soloKtvEditViewModel.Yk1(C659830Pne.LIZ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        SoloKtvTimelineManager soloKtvTimelineManager;
        IPlayer iPlayer;
        super.onPause();
        SoloKtvEditViewModel soloKtvEditViewModel = this.d;
        if (soloKtvEditViewModel != null && (soloKtvTimelineManager = soloKtvEditViewModel.b) != null && (iPlayer = soloKtvTimelineManager.LJIIIZ) != null && iPlayer.isPlaying()) {
            this.j = true;
            SoloKtvEditViewModel soloKtvEditViewModel2 = this.d;
            if (soloKtvEditViewModel2 != null) {
                soloKtvEditViewModel2.Yk1(C659830Pne.LIZ);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.g = surface;
        return false;
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment
    public final void uV(View view) {
        KtvMusic music;
        int i;
        int i2;
        long jLJIILIIL;
        String strLJIJJ;
        MutableLiveData<C660160PoB> mutableLiveData;
        C660160PoB value;
        MutableLiveData<C660160PoB> mutableLiveData2;
        C660160PoB value2;
        MutableLiveData<C660160PoB> mutableLiveData3;
        C660160PoB value3;
        MusicPanel value4;
        super.uV(view);
        SoloKtvEditViewModel soloKtvEditViewModel = this.d;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659820Pnd.LIZ);
        }
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.d;
        if (soloKtvEditViewModel2 != null) {
            soloKtvEditViewModel2.Yk1(C659810Pnc.LIZ);
        }
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value4 = interfaceC1162704ZyAl1.getValue()) != null) {
            music = value4.getMusic();
        } else {
            music = null;
        }
        SoloKtvEditViewModel soloKtvEditViewModel3 = this.d;
        int i3 = 50;
        if (soloKtvEditViewModel3 != null && (mutableLiveData3 = soloKtvEditViewModel3.a) != null && (value3 = mutableLiveData3.getValue()) != null) {
            i = value3.LIZIZ;
        } else {
            i = 50;
        }
        SoloKtvEditViewModel soloKtvEditViewModel4 = this.d;
        if (soloKtvEditViewModel4 != null && (mutableLiveData2 = soloKtvEditViewModel4.a) != null && (value2 = mutableLiveData2.getValue()) != null) {
            i3 = value2.LIZ;
        }
        SoloKtvEditViewModel soloKtvEditViewModel5 = this.d;
        if (soloKtvEditViewModel5 != null && (mutableLiveData = soloKtvEditViewModel5.a) != null && (value = mutableLiveData.getValue()) != null) {
            i2 = value.LIZJ;
        } else {
            i2 = 0;
        }
        if (music != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        String str = "";
        if (music == null || (strLJIJJ = music.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        String str2 = C652510Pbq.LIZ().l;
        if (str2 != null) {
            str = str2;
        }
        C652710PcA.LJJJJJL(jLJIILIIL, strLJIJJ, str, "video_edit_page", i3, i, null, Integer.valueOf(i2), 64);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C653900Pe5 c653900Pe5LIZ;
        long jLIZIZ;
        MutableLiveData<C660160PoB> mutableLiveData;
        MutableLiveData<C660160PoB> mutableLiveData2;
        C653900Pe5 c653900Pe5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h6_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FakeViewRoot fakeViewRoot = (FakeViewRoot) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = (SoloKtvEditViewModel) ViewModelProviders.of(this).get(SoloKtvEditViewModel.class);
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null) {
            c653900Pe5LIZ = C653880Pe3.LIZ(c653900Pe5);
        } else {
            c653900Pe5LIZ = null;
        }
        SoloKtvEditViewModel soloKtvEditViewModel = this.d;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(new C660170PoC(requireActivity(), c653900Pe5LIZ, fakeViewRoot, 0, null, 24));
        }
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.d;
        if (soloKtvEditViewModel2 != null && (mutableLiveData2 = soloKtvEditViewModel2.a) != null) {
            C307640Bux.LIZ(mutableLiveData2, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.fragment.PracticePreviewFragment.onViewCreated.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Float.valueOf(((C660160PoB) obj).LIZLLL);
                }
            }, new AObjectS153S0100000_15(this, 60));
        }
        SoloKtvEditViewModel soloKtvEditViewModel3 = this.d;
        if (soloKtvEditViewModel3 != null && (mutableLiveData = soloKtvEditViewModel3.a) != null) {
            C307640Bux.LIZ(mutableLiveData, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.fragment.PracticePreviewFragment.onViewCreated.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C660160PoB) obj).LJFF;
                }
            }, new AObjectS153S0100000_15(this, 61));
        }
        PreviewProgressView previewProgressView = (PreviewProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uj7);
        this.f = previewProgressView;
        if (previewProgressView != null) {
            previewProgressView.setDragProgressListener(new ALambdaS899S0100000_15(this, 325));
        }
        PreviewProgressView previewProgressView2 = this.f;
        if (previewProgressView2 != null) {
            previewProgressView2.setProgress(0.0f);
        }
        SoloKtvEditViewModel soloKtvEditViewModel4 = this.d;
        if (soloKtvEditViewModel4 != null) {
            SoloKtvTimelineManager soloKtvTimelineManager = soloKtvEditViewModel4.b;
            if (soloKtvTimelineManager != null) {
                jLIZIZ = soloKtvTimelineManager.LJI();
            } else {
                jLIZIZ = 0;
            }
            SegmentSelectResult segmentSelectResultBl1 = C652510Pbq.LIZ().bl1();
            if (segmentSelectResultBl1 != null && jLIZIZ > segmentSelectResultBl1.LIZIZ() - segmentSelectResultBl1.LIZLLL()) {
                jLIZIZ = segmentSelectResultBl1.LIZIZ() - segmentSelectResultBl1.LIZLLL();
            }
            PreviewProgressView previewProgressView3 = this.f;
            if (previewProgressView3 != null) {
                previewProgressView3.setProgressText(C658210Pl2.LIZIZ(jLIZIZ));
            }
        }
        TextureView textureView = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xz0);
        this.e = textureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS52S0100000_15(this, 13));
        }
        C660330PoS c660330PoS = new C660330PoS();
        c660330PoS.n = this.d;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.b___res_0x7f0a12ce, c660330PoS);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uk0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywy);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().fl1("preview");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12a1, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @Override // android.view.TextureView.SurfaceTextureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r6, int r7, int r8) {
        /*
            r5 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.graphics.SurfaceTexture r1 = r5.g
            if (r1 == 0) goto L34
            android.view.TextureView r0 = r5.e
            if (r0 == 0) goto L34
            r0.setSurfaceTexture(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto L34
            r4 = 0
        L15:
            com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel r3 = r5.d
            if (r3 == 0) goto L28
            X.0Pnb r2 = new X.0Pnb
            android.view.Surface r1 = new android.view.Surface
            android.graphics.SurfaceTexture r0 = r5.g
            r1.<init>(r0)
            r2.<init>(r1, r7, r8)
            r3.Yk1(r2)
        L28:
            if (r4 == 0) goto L33
            com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel r1 = r5.d
            if (r1 == 0) goto L33
            X.0Pne r0 = X.C659830Pne.LIZ
            r1.Yk1(r0)
        L33:
            return
        L34:
            r5.g = r6
            r4 = 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.fragment.PracticePreviewFragment.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
    }
}
