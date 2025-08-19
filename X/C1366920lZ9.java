package X;

import Y.AObjectS32S1300000_29;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.WeatherModel;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;

/* renamed from: X.0lZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1366920lZ9 extends AbstractViewOnClickListenerC1395280mIt {
    public final /* synthetic */ StickerWrapper f;
    public final /* synthetic */ FragmentActivity g;
    public final /* synthetic */ VideoPublishEditModel h;
    public final /* synthetic */ String i;
    public final /* synthetic */ C1366900lZ7 j;

    @Override // X.AbstractViewOnClickListenerC1395280mIt
    public final void LIZ(View view) {
        if (C739500Ssr.LJIIZILJ(this.f.a)) {
            final C1366900lZ7 c1366900lZ7 = this.j;
            final FragmentActivity fragmentActivity = this.g;
            final StickerWrapper stickerWrapper = this.f;
            String strLIZ = C1GAI.LIZ(7);
            c1366900lZ7.getClass();
            int i = stickerWrapper.c;
            if (i != 2 && i != 5) {
                stickerWrapper.c = 2;
                c1366900lZ7.b.LJIL();
                C1375450lmu.LIZJ(fragmentActivity).a.LIZ(strLIZ).observe(fragmentActivity, new C08VT<LiveDataWrapper<WeatherModel>>() { // from class: X.0lZ8
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
                        if (liveDataWrapper != null) {
                            int i2 = C0G70.LIZ[liveDataWrapper.LIZIZ.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    stickerWrapper.c = 3;
                                    c1366900lZ7.b.LJJ();
                                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110815, c1366900lZ7.a);
                                    return;
                                }
                                return;
                            }
                            if (liveDataWrapper.LIZ == 0) {
                                return;
                            }
                            C1375450lmu.LIZJ(fragmentActivity).f = ((WeatherModel) liveDataWrapper.LIZ).LJJLIIIJLJLI();
                            c1366900lZ7.i2(fragmentActivity, stickerWrapper);
                        }
                    }
                });
            }
        } else {
            C1366900lZ7 c1366900lZ72 = this.j;
            StickerWrapper stickerWrapper2 = this.f;
            c1366900lZ72.getClass();
            int i2 = stickerWrapper2.c;
            if (i2 != 2 && i2 != 5) {
                this.j.i2(this.g, this.f);
            } else {
                return;
            }
        }
        CreativeMonitorExperiment.LJII("prop_click", new AObjectS32S1300000_29(this, this.f, this.i, this.h, 1));
    }

    public C1366920lZ9(C1366900lZ7 c1366900lZ7, StickerWrapper stickerWrapper, FragmentActivity fragmentActivity, VideoPublishEditModel videoPublishEditModel, String str) {
        this.j = c1366900lZ7;
        this.f = stickerWrapper;
        this.g = fragmentActivity;
        this.h = videoPublishEditModel;
        this.i = str;
    }
}
