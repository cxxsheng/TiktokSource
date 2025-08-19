package X;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import java.util.ArrayList;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Sw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741460Sw1 extends AbstractC741320Svn<C741450Sw0> {
    public InterfaceC741480Sw3 d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C741460Sw1(InterfaceC741310Svm interfaceC741310Svm) {
        super(interfaceC741310Svm);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String str = ((EffectModel) ((ArrayList) this.b).get(i)).category;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "trans", false, 2, null)) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        C741450Sw0 c741450Sw0 = new C741450Sw0(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1df6, viewGroup, false));
        if (i == 2) {
            CircleDraweeView circleDraweeView = c741450Sw0.c;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(circleDraweeView, new ViewOnTouchListenerC1018903rs(1.2f, 100L, circleDraweeView, null));
            return c741450Sw0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c741450Sw0.c, null);
        return c741450Sw0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C741450Sw0 c741450Sw0 = (C741450Sw0) viewHolder;
        EffectModel effectModel = (EffectModel) ((ArrayList) this.b).get(i);
        int iLLLLIL = LLLLIL(i);
        if (effectModel == null) {
            c741450Sw0.getClass();
            return;
        }
        c741450Sw0.b.setText(effectModel.name);
        if (!TextUtils.isEmpty(effectModel.iconUrl) && !effectModel.iconUrl.equals(c741450Sw0.c.getTag())) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.eff22", "islocres8", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (Integer.parseInt(effectModel.key) >= 0) {
                CircleDraweeView circleDraweeView = c741450Sw0.c;
                String str = effectModel.iconUrl;
                Bitmap.Config config = Bitmap.Config.RGB_565;
                circleDraweeView.getClass();
                C677510Qb4.LIZIZ(circleDraweeView, str, config);
            } else {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(c741450Sw0.c.getContext().getResources(), effectModel.iconUrl, "drawable", c741450Sw0.c.getContext().getPackageName());
                CircleDraweeView circleDraweeView2 = c741450Sw0.c;
                circleDraweeView2.setImageDrawable(circleDraweeView2.getResources().getDrawable(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
            }
            c741450Sw0.c.setTag(effectModel.iconUrl);
        }
        if (c741450Sw0.e == iLLLLIL) {
            return;
        }
        c741450Sw0.e = iLLLLIL;
        if (iLLLLIL != 2) {
            if (iLLLLIL != 4) {
                if (iLLLLIL != 8) {
                    if (iLLLLIL != 16) {
                        if (iLLLLIL != 32) {
                            return;
                        }
                        c741450Sw0.a.setVisibility(0);
                        c741450Sw0.h2();
                        return;
                    }
                    c741450Sw0.h2();
                    c741450Sw0.a.setVisibility(8);
                    return;
                }
                c741450Sw0.a.setVisibility(0);
                c741450Sw0.a.setImageResource(R.drawable.__res_0x7f080657);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c741450Sw0.a, "rotation", 0.0f, 360.0f);
                c741450Sw0.d = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(800L);
                c741450Sw0.d.setRepeatMode(1);
                c741450Sw0.d.setRepeatCount(-1);
                c741450Sw0.d.setInterpolator(new LinearInterpolator());
                c741450Sw0.d.start();
                return;
            }
            c741450Sw0.a.setVisibility(8);
            return;
        }
        c741450Sw0.h2();
        c741450Sw0.a.setVisibility(0);
    }
}
