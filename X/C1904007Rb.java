package X;

import X.C1904207Rd;
import Y.ACListenerS17S0200000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1904007Rb<T extends C1904207Rd> extends C0XF0<T, C07RT> {
    public final boolean b;
    public Function1<? super C07RT, Unit> c;

    public C1904007Rb(boolean z) {
        this.b = z;
    }

    @Override // X.C0XF0
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public C07RT LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d433c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C07RT c07rt = new C07RT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c07rt.e.setEnableEffect(false);
        Function1<? super C07RT, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(c07rt);
        }
        return c07rt;
    }

    @Override // X.C0XF0
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(final C1904207Rd item, C07RT holder) {
        float f;
        TextView textView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(item.h);
        sb.append(", check: ");
        sb.append(item.n);
        sb.append(", holder: ");
        sb.append(holder.hashCode());
        ALogger.d("SwitchSettingItem", StringBuilderCache.release(sb));
        item.LJFF();
        holder.h2(item);
        final LiveSwitchButton liveSwitchButton = holder.e;
        liveSwitchButton.setOnCheckedChangeListener(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, null);
        holder.e.setChecked(item.n);
        if (item.l) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        liveSwitchButton.setAlpha(f);
        holder.g.setVisibility(8);
        View.OnClickListener onClickListenerLJII = item.LJII();
        if (onClickListenerLJII != null) {
            holder.g.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.g, onClickListenerLJII);
        }
        TextView textView2 = holder.f;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        Pair<String, View.OnClickListener> pairLJI = item.LJI();
        if (pairLJI != null && (textView = holder.f) != null) {
            textView.setVisibility(0);
            textView.setText(pairLJI.getFirst());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, pairLJI.getSecond());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.e, new ACListenerS17S0200000_3(item, holder, 101));
        if (this.b) {
            TextView textView3 = holder.a;
            if (textView3 != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            }
            TextView textView4 = holder.b;
            if (textView4 != null) {
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e87));
            }
            TextView textView5 = holder.f;
            if (textView5 != null) {
                textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e87));
            }
            LiveSwitchButton liveSwitchButton2 = holder.e;
            if (liveSwitchButton2 != null) {
                liveSwitchButton2.setSwitchBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e88));
            }
        }
        holder.itemView.setFocusable(true);
        holder.itemView.setClickable(true);
        LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.07Rm
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(item.l);
                info.setChecked(liveSwitchButton.isChecked());
                info.setClassName(Switch.class.getName());
                info.setContentDescription(item.h);
                info.setRoleDescription(item.i);
            }
        });
    }
}
