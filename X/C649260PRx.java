package X;

import Y.AObjectS153S0100000_15;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649260PRx {
    public final LifecycleOwner LIZ;
    public final InterfaceC649360PSh LIZIZ;
    public final String LIZJ;
    public ImageView LIZLLL;

    public final void LIZ(boolean z) {
        ImageView imageView = this.LIZLLL;
        if (imageView != null) {
            if (z) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f086e20);
            } else {
                imageView.setBackgroundResource(R.drawable.__res_0x7f086e1d);
            }
        }
        ImageView imageView2 = this.LIZLLL;
        if (imageView2 != null) {
            imageView2.setSelected(z);
        }
    }

    public final void LIZIZ(boolean z) {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        boolean zBooleanValue;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value3;
        MutableLiveData<Boolean> mutableLiveData2;
        if (z) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ.el1()) != null && (value3 = interfaceC1162704ZyEl12.getValue()) != null && (mutableLiveData2 = value3.n) != null) {
                mutableLiveData2.observe(this.LIZ, new AObjectS153S0100000_15(this, 149));
            }
            InterfaceC649360PSh interfaceC649360PSh = this.LIZIZ;
            if (interfaceC649360PSh != null && (curState = interfaceC649360PSh.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && KtvUtilsKt.LJJIIJZLJL(musicPanelLIZIZ)) {
                ImageView imageView = this.LIZLLL;
                if (imageView != null) {
                    imageView.setAlpha(1.0f);
                }
                ImageView imageView2 = this.LIZLLL;
                if (imageView2 != null) {
                    imageView2.setTag(Boolean.TRUE);
                }
                C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
                if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null && (value2 = mutableLiveData.getValue()) != null) {
                    zBooleanValue = value2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                LIZ(zBooleanValue);
            } else {
                ImageView imageView3 = this.LIZLLL;
                if (imageView3 != null) {
                    imageView3.setAlpha(0.5f);
                }
                ImageView imageView4 = this.LIZLLL;
                if (imageView4 != null) {
                    imageView4.setTag(Boolean.FALSE);
                }
                ImageView imageView5 = this.LIZLLL;
                if (imageView5 != null) {
                    imageView5.setSelected(false);
                }
            }
        } else {
            ImageView imageView6 = this.LIZLLL;
            if (imageView6 != null) {
                imageView6.setAlpha(0.5f);
            }
            ImageView imageView7 = this.LIZLLL;
            if (imageView7 != null) {
                imageView7.setTag(Boolean.FALSE);
            }
            ImageView imageView8 = this.LIZLLL;
            if (imageView8 != null) {
                imageView8.setSelected(false);
            }
        }
        ImageView imageView9 = this.LIZLLL;
        if (imageView9 != null) {
            if (imageView9.isSelected()) {
                imageView9.setBackgroundResource(R.drawable.__res_0x7f086e20);
            } else {
                imageView9.setBackgroundResource(R.drawable.__res_0x7f086e1d);
            }
        }
    }

    public C649260PRx(LifecycleOwner lifecycleOwner, InterfaceC649360PSh interfaceC649360PSh, String requestPage) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = interfaceC649360PSh;
        this.LIZJ = requestPage;
    }
}
