package X;

import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.StaticImageReuseExternalImageExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC874340YBp extends AbstractC1331410kds<Aweme> {
    public C874250YBg f;
    public final C874420YBx g;

    public boolean k2() {
        return true;
    }

    public int[] j2() {
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YBx] */
    public AbstractC874340YBp(View view) {
        super(view);
        this.g = new InterfaceC1892620zF3() { // from class: X.0YBx
            @Override // X.InterfaceC1892620zF3
            public final void LIZIZ() {
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC1892620zF3
            public final void LIZ() {
                AbstractC874340YBp abstractC874340YBp = this.LIZ;
                if (!abstractC874340YBp.d && ABManager.getInstance().getBooleanValue(true, "stop_main_anim_when_invisible", 31744, false)) {
                    abstractC874340YBp.b.stopAnimation();
                }
            }
        };
    }

    public void l2(UrlModel urlModel, String str) {
        m2(urlModel, str, null);
    }

    public boolean o2(String sceneTag, Video video) {
        if (h2()) {
            int i = C1893800zGx.LIZ;
            SmartImageView coverView = this.b;
            boolean zK2 = k2();
            C874250YBg c874250YBg = this.f;
            Intrinsics.checkNotNullParameter(coverView, "coverView");
            Intrinsics.checkNotNullParameter(video, "video");
            Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
            if (C1893800zGx.LIZIZ(coverView, video, sceneTag, zK2, c874250YBg, null, true, null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m2(UrlModel urlModel, String str, ImageDisplayListener imageDisplayListener) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        int[] iArrJ2 = j2();
        if (iArrJ2 != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrJ2);
        }
        if (imageDisplayListener == null) {
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId(str);
            lightenImageRequestBuilderLoad.display();
        } else {
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId(str);
            lightenImageRequestBuilderLoad.display(imageDisplayListener);
        }
        T t2 = this.a;
        if (t2 != 0 && ((Aweme) t2).getVideo() != null && !StaticImageReuseExternalImageExperiment.LIZ()) {
            ((Aweme) this.a).getVideo().setCachedOuterCoverUrl(urlModel);
            ((Aweme) this.a).getVideo().setCachedOuterCoverSize(iArrJ2);
        }
    }
}
