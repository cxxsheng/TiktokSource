package com.bytedance.android.live.soloktv.fragment;

import X.C659810Pnc;
import X.C659820Pnd;
import X.C659830Pne;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.SoloKtvActivity;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvPreviewFragment extends BaseSoloKtvFragment implements TextureView.SurfaceTextureListener {
    public TextureView d;
    public View e;
    public View f;
    public SoloKtvEditViewModel g;
    public SurfaceTexture h;
    public ImageView j;
    public boolean k;
    public final CompositeDisposable l = new CompositeDisposable();

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/fragment/SoloKtvPreviewFragment";
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SoloKtvPreviewFragment";
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        SoloKtvEditViewModel soloKtvEditViewModel = this.g;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659820Pnd.LIZ);
        }
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.g;
        if (soloKtvEditViewModel2 != null) {
            soloKtvEditViewModel2.Yk1(C659810Pnc.LIZ);
        }
        this.l.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        SoloKtvEditViewModel soloKtvEditViewModel;
        super.onResume();
        if (this.k && (soloKtvEditViewModel = this.g) != null) {
            soloKtvEditViewModel.Yk1(C659830Pne.LIZ);
        }
    }

    public final void AV() {
        SoloKtvEditViewModel soloKtvEditViewModel = this.g;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659820Pnd.LIZ);
        }
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.g;
        if (soloKtvEditViewModel2 != null) {
            soloKtvEditViewModel2.Yk1(C659810Pnc.LIZ);
        }
        startActivity(new Intent(getContext(), (Class<?>) SoloKtvActivity.class));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        SoloKtvTimelineManager soloKtvTimelineManager;
        IPlayer iPlayer;
        super.onPause();
        SoloKtvEditViewModel soloKtvEditViewModel = this.g;
        if (soloKtvEditViewModel != null && (soloKtvTimelineManager = soloKtvEditViewModel.b) != null && (iPlayer = soloKtvTimelineManager.LJIIIZ) != null && iPlayer.isPlaying()) {
            this.k = true;
            SoloKtvEditViewModel soloKtvEditViewModel2 = this.g;
            if (soloKtvEditViewModel2 != null) {
                soloKtvEditViewModel2.Yk1(C659830Pne.LIZ);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.h = surface;
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.g = (SoloKtvEditViewModel) ViewModelProviders.of(this).get(SoloKtvEditViewModel.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.fragment.SoloKtvPreviewFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d416e, viewGroup, false);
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
            android.graphics.SurfaceTexture r1 = r5.h
            if (r1 == 0) goto L34
            android.view.TextureView r0 = r5.d
            if (r0 == 0) goto L34
            r0.setSurfaceTexture(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto L34
            r4 = 0
        L15:
            com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel r3 = r5.g
            if (r3 == 0) goto L28
            X.0Pnb r2 = new X.0Pnb
            android.view.Surface r1 = new android.view.Surface
            android.graphics.SurfaceTexture r0 = r5.h
            r1.<init>(r0)
            r2.<init>(r1, r7, r8)
            r3.Yk1(r2)
        L28:
            if (r4 == 0) goto L33
            com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel r1 = r5.g
            if (r1 == 0) goto L33
            X.0Pne r0 = X.C659830Pne.LIZ
            r1.Yk1(r0)
        L33:
            return
        L34:
            r5.h = r6
            r4 = 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.fragment.SoloKtvPreviewFragment.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
    }
}
