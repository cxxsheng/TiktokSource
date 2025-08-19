package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadMgr;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextAdapter;
import com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744150T0w extends AbstractLoadingLayout {
    public Map<Integer, View> f;
    public final List<EffectTextBean> g;
    public final EffectTextAdapter h;
    public final LinearLayoutManager i;

    public final void LJFF() {
        int iIndexOf;
        EffectTextAdapter effectTextAdapter;
        int i;
        for (EffectTextBean effectTextBean : this.g) {
            if (effectTextBean.LJ.LIZ()) {
                if (effectTextBean != null && (iIndexOf = ((ArrayList) this.g).indexOf(effectTextBean)) != -1 && (i = (effectTextAdapter = this.h).e) != iIndexOf) {
                    effectTextAdapter.e = iIndexOf;
                    if (i != -1) {
                        effectTextAdapter.notifyItemChanged(i);
                    }
                    int i2 = effectTextAdapter.e;
                    if (i2 != -1) {
                        effectTextAdapter.notifyItemChanged(i2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final void LIZLLL(int i) {
        int i2;
        View view = this.a;
        int i3 = 0;
        if (view != null) {
            if (i == 0) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view.setVisibility(i2);
        }
        View view2 = this.b;
        if (i != 1) {
            i3 = 8;
        }
        view2.setVisibility(i3);
    }

    public final void LJI(EffectTextBean effectTextBean) {
        Intrinsics.checkNotNullParameter(effectTextBean, "effectTextBean");
        int iIndexOf = ((ArrayList) this.g).indexOf(effectTextBean);
        if (iIndexOf >= 0) {
            this.h.notifyItemChanged(iIndexOf);
        }
    }

    public final View LJ(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.ef.EffectTextPanelView", "com_ss_android_ugc_aweme_editSticker_text_effect_EffectTextPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.tools.view.widget.AbstractLoadingLayout
    public final View LIZJ(Context context, int i, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DoubleColorBallAnimationLayout(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C744150T0w(Context context, EffectDownloadMgr textDownloader, EffectDownloadMgr fontDownloader, Function2 function2) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textDownloader, "textDownloader");
        Intrinsics.checkNotNullParameter(fontDownloader, "fontDownloader");
        this.f = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        EffectTextAdapter effectTextAdapter = new EffectTextAdapter(arrayList, textDownloader, fontDownloader, function2);
        this.h = effectTextAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(0);
        this.i = linearLayoutManager;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0fda, this, true);
        ((RecyclerView) LJ(R.id.wnd)).setLayoutManager(linearLayoutManager);
        ((RecyclerView) LJ(R.id.wnd)).setAdapter(effectTextAdapter);
    }
}
