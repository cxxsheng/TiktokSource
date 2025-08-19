package X;

import Y.ACListenerS2S1200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08LE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08LE extends FrameLayout {
    public Map<Integer, View> a;
    public List<SearchMusicHeaderInfoItem> b;
    public final Set<C08MI> c;
    public final Lazy d;
    public final Lazy e;

    private final int getSelectedTextColor() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int getUnSelectedTextColor() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final void LIZJ() {
        List<SearchMusicHeaderInfoItem> list = this.b;
        if (list != null) {
            LIZIZ((DuxTextView) LIZ(R.id._281_res_0x7f0abd91), list.get(0), "qishui_music");
            LIZIZ((DuxTextView) LIZ(R.id._283_res_0x7f0abd93), list.get(1), "aweme_music");
        }
    }

    public final void setOnFilterChangeListener(C08MI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.add(listener);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.mu.fi.SearchMusicFilterView", "com_ss_android_ugc_aweme_discover_adapter_music_filter_SearchMusicFilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08LE(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = new LinkedHashSet();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 175));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 176));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3181, this, true);
    }

    public final void LIZIZ(DuxTextView duxTextView, SearchMusicHeaderInfoItem searchMusicHeaderInfoItem, String str) {
        duxTextView.setText(searchMusicHeaderInfoItem.getTitle());
        Integer numIsSelected = searchMusicHeaderInfoItem.isSelected();
        if (numIsSelected != null && numIsSelected.intValue() == 1) {
            duxTextView.setTextColor(getSelectedTextColor());
            duxTextView.setTypeface(duxTextView.getTypeface(), 1);
        } else {
            duxTextView.setTextColor(getUnSelectedTextColor());
            duxTextView.setTypeface(duxTextView.getTypeface(), 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS2S1200000_4(searchMusicHeaderInfoItem, this, str, 0));
    }
}
