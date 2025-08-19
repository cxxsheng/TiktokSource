package com.bytedance.android.livesdk.chatroom.ui.decoration;

import X.C0AGC;
import X.C1480470oWI;
import X.C1621630sBy;
import Y.ACListenerS41S0100000_3;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class SetupPreviewStickerFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int j = 0;
    public RoomDecoration d;
    public DataCenter g;
    public Map<Integer, View> c = new LinkedHashMap();
    public List<? extends C0AGC> e = CollectionsKt__CollectionsKt.emptyList();
    public C0AGC f = new C0AGC();
    public final Lazy h = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 669));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/decoration/SetupPreviewStickerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SetupPreviewStickerFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void vV() {
        String string;
        int i;
        Editable text;
        AppCompatEditText appCompatEditText = (AppCompatEditText) _$_findCachedViewById(R.id.hev);
        if (appCompatEditText == null || (text = appCompatEditText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        int length = string.length();
        int iLJJJLIIL = C1480470oWI.LJJJLIIL(this.d);
        TextView textView = (TextView) _$_findCachedViewById(R.id.z_9_res_0x7f0aab6b);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(length);
            sb.append('/');
            sb.append(iLJJJLIIL);
            sb.append(')');
            textView.setText(StringBuilderCache.release(sb));
        }
        if (length < iLJJJLIIL) {
            i = R.color.__res_0x7f0623b2;
        } else {
            i = R.color.__res_0x7f0622cd;
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.z_9_res_0x7f0aab6b);
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(i));
        }
    }

    public final void wV() {
        boolean zLIZJ = this.f.LIZJ();
        UtilityKotlinExtentionsKt.LJJIFFI(_$_findCachedViewById(R.id.hev), zLIZJ);
        UtilityKotlinExtentionsKt.LJJIFFI(_$_findCachedViewById(R.id.z_9_res_0x7f0aab6b), zLIZJ);
        if (zLIZJ) {
            ((TextView) _$_findCachedViewById(R.id.hev)).removeTextChangedListener((TextWatcher) this.h.getValue());
            ((TextView) _$_findCachedViewById(R.id.hev)).addTextChangedListener((TextWatcher) this.h.getValue());
            vV();
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.hev)).removeTextChangedListener((TextWatcher) this.h.getValue());
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void xV(C0AGC c0agc) {
        final String strLIZ;
        String scheduledTimeWords;
        if (c0agc.LIZLLL()) {
            DataCenter dataCenter = this.g;
            ScheduledSettingInfo scheduledSettingInfo = null;
            if (dataCenter != null) {
                scheduledSettingInfo = (ScheduledSettingInfo) dataCenter.get("data_live_scheduled_info", (String) new ScheduledSettingInfo(false, false, 0, null, 0, 0, null));
            }
            if (scheduledSettingInfo != null && (scheduledTimeWords = scheduledSettingInfo.getScheduledTimeWords()) != null && scheduledTimeWords.length() > 0) {
                c0agc.LIZLLL = scheduledTimeWords;
            }
            String str = c0agc.LIZLLL;
            if (str == null || StringsKt__StringsKt.isBlank(str)) {
                c0agc.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f119a37);
            }
        }
        if (c0agc.LIZJ()) {
            strLIZ = String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hev)).getText());
        } else if (c0agc.LIZLLL()) {
            strLIZ = c0agc.LIZLLL;
        } else {
            strLIZ = c0agc.LIZ();
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) _$_findCachedViewById(R.id.eyo));
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.eyo), new Runnable() { // from class: X.0oWY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.a._$_findCachedViewById(R.id.eyo), iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                DecorationView decorationView = new DecorationView((ViewGroup) this.a._$_findCachedViewById(R.id.eyo), new RoomDecoration(this.a.d), false, true, new int[]{i2, i2 + this.a._$_findCachedViewById(R.id.eyo).getHeight(), i, i + this.a._$_findCachedViewById(R.id.eyo).getWidth()}, null);
                ((ViewGroup) this.a._$_findCachedViewById(R.id.eyo)).addView(decorationView);
                decorationView.setText(strLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(decorationView, new ACListenerS41S0100000_3(this.a, 144));
            }
        });
    }

    public final void uV(View view, boolean z) {
        TextView textView;
        int i;
        int i2;
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            return;
        }
        if (view != null) {
            if (z) {
                i2 = R.drawable.__res_0x7f086528;
            } else {
                i2 = R.drawable.__res_0x7f086529;
            }
            view.setBackgroundResource(i2);
        }
        if ((view instanceof TextView) && (textView = (TextView) view) != null) {
            if (z) {
                i = R.color.__res_0x7f062314;
            } else {
                i = R.color.__res_0x7f062315;
            }
            textView.setTextColor(C1621630sBy.LJ(i));
        }
        if (z) {
            xV(this.f);
            boolean zLIZLLL = this.f.LIZLLL();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b133);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.z___res_0x7f0aab6e);
            if (zLIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIII);
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b134));
                strLJJIII = StringBuilderCache.release(sb);
            }
            textView2.setText(strLJJIII);
            wV();
            vV();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x011c, code lost:
    
        r5 = r9.iterator();
        r4 = false;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0126, code lost:
    
        if (r5.hasNext() == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0128, code lost:
    
        r0 = r5.next();
        r1 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012e, code lost:
    
        if (r2 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0130, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x013d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((X.C0AGC) r0).LIZ(), r7) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013f, code lost:
    
        r6.element = r2;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0142, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0144, code lost:
    
        if (r4 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0146, code lost:
    
        if (r8 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0148, code lost:
    
        r6.element = r9.indexOf(r8);
     */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, X.0oWa] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.decoration.SetupPreviewStickerFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bea, viewGroup, false);
    }
}
