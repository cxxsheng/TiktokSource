package com.bytedance.android.live.broadcast.dialog;

import X.C1439405dV;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C2585009xt;
import X.C297850BfA;
import X.C456701jO;
import X.C945080aal;
import Y.ACListenerS238S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS531S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.LivePrivilegeSettingApi;
import com.bytedance.android.live.broadcast.api.model.FansClubSwitchResponse;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS108S0101000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class FansClubSettingDetailDialog extends LiveDialogFragment {
    public static final C1439405dV Companion = new C1439405dV();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int currentFansClubType = 1;
    public Disposable disposable;
    public C2585009xt fansClubConfig;

    @JvmStatic
    public static final void open(Context context, C2585009xt c2585009xt) {
        Companion.getClass();
        C1439405dV.LIZ(context, c2585009xt);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final void cancelNetwork() {
        Disposable disposable = this.disposable;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        cancelNetwork();
        _$_clearFindViewByIdCache();
    }

    public final void openRuleSchema() {
        String str;
        ILiveService liveService;
        C2585009xt c2585009xt = this.fansClubConfig;
        if (c2585009xt != null && (str = c2585009xt.d) != null && str.length() > 0 && (liveService = TTLiveService.getLiveService()) != null) {
            liveService.handleSchema(getContext(), Uri.parse(str));
        }
    }

    public final void updateFansClubType() {
        if (this.currentFansClubType == 2) {
            ((ImageView) _$_findCachedViewById(R.id.hdp)).setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.o5s)).setVisibility(8);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.hdp)).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.o5s)).setVisibility(0);
        }
    }

    private final void initViews() {
        int i;
        C2585009xt c2585009xt = this.fansClubConfig;
        if (c2585009xt != null) {
            i = c2585009xt.a;
        } else {
            i = 1;
        }
        this.currentFansClubType = i;
        updateFansClubType();
        Context context = getContext();
        if (context != null) {
            initFansClubRuleView(context);
        }
        ((TextView) _$_findCachedViewById(R.id.o5u)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11abe6, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        ((TextView) _$_findCachedViewById(R.id._1_j_res_0x7f0ab7a7)).getText();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hdq), new ACListenerS40S0100000_2(this, 189));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.o5t), new ACListenerS40S0100000_2(this, BuildConfig.VERSION_CODE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nh__res_0x7f0a5ac9), new ACListenerS40S0100000_2(this, 191));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setAnimationType("right");
        setShouldUseNewPanel(true);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void doChangeFansClubType(int i) {
        cancelNetwork();
        Observable<FansClubSwitchResponse> observableSwitchFansClubType = ((LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class)).switchFansClubType(i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.disposable = observableSwitchFansClubType.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS108S0101000_2(this, i, 0), 1), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(4), 1));
    }

    public final void sendDialogClickEvent(boolean z) {
        String str;
        if (z) {
            str = "立即切换";
        } else {
            str = "暂不切换";
        }
        HashMap map = new HashMap();
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("click_area", str);
        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_ecom_fansclub_pop_click", map, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeFansClubType(int r5) {
        /*
            r4 = this;
            int r0 = r4.currentFansClubType
            if (r0 != r5) goto L5
            return
        L5:
            r0 = 2
            if (r5 != r0) goto L4f
            java.lang.String r2 = "shopping_fans_club"
        La:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "EVENT_ORIGIN_FEATURE"
            java.lang.String r0 = "TEMAI"
            r3.put(r1, r0)
            java.lang.String r0 = "club_mode"
            r3.put(r0, r2)
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
            java.lang.String r0 = "anchor_id"
            r3.put(r0, r1)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.String r1 = "livesdk_anchor_fans_club_mode_click"
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.sendLog(r1, r3, r0)
            X.09xt r2 = r4.fansClubConfig
            r1 = 1
            if (r2 == 0) goto L5c
            boolean r0 = r2.b
            if (r0 != r1) goto L52
            kotlin.jvm.internal.ALambdaS150S0101000_2 r1 = new kotlin.jvm.internal.ALambdaS150S0101000_2
            r0 = 0
            r1.<init>(r4, r5, r0)
            r4.showConfirmDialog(r1)
            return
        L4f:
            java.lang.String r2 = "live_fans_club"
            goto La
        L52:
            java.lang.String r1 = r2.c
            if (r1 == 0) goto L5c
            int r0 = r1.length()
            if (r0 != 0) goto L63
        L5c:
            r0 = 2131864544(0x7f11abe0, float:1.9363049E38)
            java.lang.String r1 = X.C1621630sBy.LJJIII(r0)
        L63:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog.changeFansClubType(int):void");
    }

    private final void initFansClubRuleView(Context context) {
        int iIndexOf$default;
        Map<String, ? extends String> value = C456701jO.LIZ.getValue();
        String text = value.get("rule_hint");
        String text2 = value.get("rule_link_hint");
        if (text == null || text.length() == 0) {
            text = context.getText(R.string.__res_0x7f11abe2);
        }
        if ((text2 == null || text2.length() == 0) && (text2 = context.getText(R.string.__res_0x7f11abe3)) == null) {
            text2 = "";
        }
        if (text != null && text.length() != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            if (text2 != null && text2.length() != 0 && (iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, text2.toString(), 0, false, 6, (Object) null)) >= 0) {
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.05jK
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.a.openRuleSchema();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(C1621630sBy.LJ(R.color.__res_0x7f061f12));
                        ds.setUnderlineText(false);
                        ds.clearShadowLayer();
                    }
                }, iIndexOf$default, text2.length() + iIndexOf$default, 17);
            }
            ((TextView) _$_findCachedViewById(R.id._1_j_res_0x7f0ab7a7)).setText(spannableStringBuilder);
            ((TextView) _$_findCachedViewById(R.id._1_j_res_0x7f0ab7a7)).setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private final void showConfirmDialog(Function0<Unit> function0) {
        boolean z;
        Map<String, ? extends String> value = C456701jO.LIZ.getValue();
        String strLJJIII = value.get("dialog_hint");
        String strLJJIII2 = value.get("dialog_hint_highlight");
        if (strLJJIII != null && strLJJIII.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11abdd)) == null) {
            strLJJIII = "";
        }
        if ((strLJJIII2 == null || strLJJIII2.length() == 0) && (strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11abde)) == null) {
            strLJJIII2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) strLJJIII);
        sb.append((Object) strLJJIII2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061f11));
        if (strLJJIII2.length() > 0) {
            spannableStringBuilder.setSpan(foregroundColorSpan, strLJJIII.length(), strLJJIII.length() + strLJJIII2.length(), 17);
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZ = 4;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LIZLLL = spannableStringBuilder;
        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11abdf);
        builder.LIZIZ(0, R.string.__res_0x7f11abdc, new ACListenerS238S0200000_2(function0, this, 0));
        builder.LIZIZ(1, R.string.__res_0x7f11abdb, new ACListenerS531S0100000_2(this, 1));
        builder.LJII();
        HashMap map = new HashMap();
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_ecom_fansclub_pop_show", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a71, viewGroup, false);
    }
}
