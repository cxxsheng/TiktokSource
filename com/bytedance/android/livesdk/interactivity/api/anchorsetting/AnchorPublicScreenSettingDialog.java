package com.bytedance.android.livesdk.interactivity.api.anchorsetting;

import X.C04YG;
import X.C07RN;
import X.C07TL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C18495076c;
import X.C1904007Rb;
import X.C1904207Rd;
import X.C1904307Re;
import X.C1905607Rr;
import X.C1905707Rs;
import X.C1905907Ru;
import X.C1906007Rv;
import X.C2359291HGy;
import X.C2432709Yk;
import X.C849740XEz;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1950507dk;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorPublicScreenSettingDialog extends LiveDialogFragment implements InterfaceC1950507dk {
    public static final C1905907Ru Companion = new Object() { // from class: X.07Ru
    };
    public final Lazy anchorAsrSetting$delegate;
    public final Lazy asrCongratsSetting$delegate;
    public final Lazy asrThanksSetting$delegate;
    public final Lazy asrWelcomeSetting$delegate;
    public TextView basicSettingTitle;
    public C849740XEz basicSettingsAdapter;
    public C18495076c commentControlSettingItem;
    public Function1<? super InterfaceC1950507dk, ? extends C18495076c> commentControlSettingProvider;
    public View contentView;
    public boolean dismiss;
    public final Lazy heightAndTextSizeSettingItem$delegate;
    public C849740XEz interactivitySettingsAdapter;
    public TextView interactivitySettingsTitle;
    public final LiveMode liveMode;
    public RecyclerView rvBasicSettings;
    public RecyclerView rvInterActivitySettings;
    public final String source;
    public final Function0<Boolean> supportAsr;

    @Override // X.InterfaceC1950507dk
    public void jumpSubpage(int i) {
    }

    @Override // X.InterfaceC1950507dk
    public C849740XEz listAdapter() {
        return null;
    }

    @Override // X.InterfaceC1950507dk
    public void refreshSettingItems() {
    }

    @Override // X.InterfaceC1950507dk
    public void dismissDialog() {
        dismiss();
    }

    private final C1905707Rs getAnchorAsrSetting() {
        return (C1905707Rs) this.anchorAsrSetting$delegate.getValue();
    }

    private final C1905607Rr getAsrCongratsSetting() {
        return (C1905607Rr) this.asrCongratsSetting$delegate.getValue();
    }

    private final C1905607Rr getAsrThanksSetting() {
        return (C1905607Rr) this.asrThanksSetting$delegate.getValue();
    }

    private final C1905607Rr getAsrWelcomeSetting() {
        return (C1905607Rr) this.asrWelcomeSetting$delegate.getValue();
    }

    private final C18495076c getHeightAndTextSizeSettingItem() {
        return (C18495076c) this.heightAndTextSizeSettingItem$delegate.getValue();
    }

    private final List<C1904307Re> getBasicSettings() {
        ArrayList arrayList = new ArrayList();
        if (PublicScreenStyleHelper.LIZ(true, this.liveMode)) {
            arrayList.add(getHeightAndTextSizeSettingItem());
        }
        return arrayList;
    }

    private final C07RN<C18495076c> getSimpleSettingItemBinder() {
        C07RN<C18495076c> c07rn = new C07RN<>(false);
        c07rn.c = AFLambdaS355S0000000_3.get$arr$(468);
        return c07rn;
    }

    private final C1904007Rb<C1904207Rd> getSwitchSettingItemBinder() {
        C1904007Rb<C1904207Rd> c1904007Rb = new C1904007Rb<>(false);
        c1904007Rb.c = AFLambdaS355S0000000_3.get$arr$(469);
        return c1904007Rb;
    }

    private final void logShow() {
        String source = this.source;
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap();
        map.put("page_from", source);
        map.put("room_id", C1906007Rv.LIZ());
        C2359291HGy.LIZLLL().sendLog("livesdk_comment_setting_panel_show", map, new Object[0]);
    }

    private final List<C1904307Re> getInteractivitySettings() {
        ArrayList arrayList = new ArrayList();
        C18495076c c18495076cInvoke = this.commentControlSettingItem;
        if (c18495076cInvoke == null) {
            Function1<? super InterfaceC1950507dk, ? extends C18495076c> function1 = this.commentControlSettingProvider;
            if (function1 != null && (c18495076cInvoke = function1.invoke(this)) != null) {
                this.commentControlSettingItem = c18495076cInvoke;
                arrayList.add(c18495076cInvoke);
            }
        } else {
            arrayList.add(c18495076cInvoke);
        }
        if (this.supportAsr.invoke().booleanValue()) {
            arrayList.add(getAnchorAsrSetting());
            if (getAnchorAsrSetting().n) {
                arrayList.add(getAsrWelcomeSetting());
                arrayList.add(getAsrThanksSetting());
                arrayList.add(getAsrCongratsSetting());
            }
        }
        return arrayList;
    }

    public final void refreshInteractivitySettings() {
        List<C1904307Re> interactivitySettings = getInteractivitySettings();
        C849740XEz c849740XEz = this.interactivitySettingsAdapter;
        RecyclerView recyclerView = null;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsAdapter");
            c849740XEz = null;
        }
        c849740XEz.setItems(interactivitySettings);
        C849740XEz c849740XEz2 = this.interactivitySettingsAdapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsAdapter");
            c849740XEz2 = null;
        }
        c849740XEz2.notifyDataSetChanged();
        if (interactivitySettings.isEmpty()) {
            TextView textView = this.interactivitySettingsTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsTitle");
                textView = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView);
            RecyclerView recyclerView2 = this.rvInterActivitySettings;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
            } else {
                recyclerView = recyclerView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView);
            return;
        }
        TextView textView2 = this.interactivitySettingsTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsTitle");
            textView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(textView2);
        RecyclerView recyclerView3 = this.rvInterActivitySettings;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
        } else {
            recyclerView = recyclerView3;
        }
        UtilityKotlinExtentionsKt.LJIL(recyclerView);
    }

    private final void reportSettingSubmit() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = getAnchorAsrSetting().j;
        boolean z5 = getAsrWelcomeSetting().j;
        boolean z6 = getAsrThanksSetting().j;
        boolean z7 = getAsrCongratsSetting().j;
        new C07TL(z4, z5, z6, z7);
        boolean z8 = true;
        if (getAnchorAsrSetting().r == 1) {
            z = true;
        } else {
            z = false;
        }
        if (getAsrWelcomeSetting().r == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getAsrThanksSetting().r == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (getAsrCongratsSetting().r != 1) {
            z8 = false;
        }
        new C07TL(z, z2, z3, z8);
        String source = this.source;
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap();
        map.put("page_from", source);
        map.put("room_id", C1906007Rv.LIZ());
        map.put("voice_recognition_before", C1906007Rv.LIZJ(z4));
        map.put("voice_recognition_after", C1906007Rv.LIZJ(z));
        map.put("welcome_recognition_before", C1906007Rv.LIZJ(z5));
        map.put("welcome_recognition_after", C1906007Rv.LIZJ(z2));
        map.put("thank_recognition_before", C1906007Rv.LIZJ(z6));
        map.put("thank_recognition_after", C1906007Rv.LIZJ(z3));
        map.put("congrats_recognition_before", C1906007Rv.LIZJ(z7));
        map.put("congrats_recognition_after", C1906007Rv.LIZJ(z8));
        C2359291HGy.LIZLLL().sendLog("livesdk_comment_setting_panel_setting_submit", map, new Object[0]);
    }

    private final void updateAnchorAsrSwitch() {
        int i;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (this.supportAsr.invoke().booleanValue()) {
            long id = 0;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                id = value.getId();
            }
            if (getAnchorAsrSetting().n) {
                i = 55;
            } else {
                i = 56;
            }
            C2432709Yk c2432709Yk = new C2432709Yk();
            c2432709Yk.a = getAnchorAsrSetting().r;
            c2432709Yk.b = getAsrWelcomeSetting().r;
            c2432709Yk.c = getAsrThanksSetting().r;
            c2432709Yk.d = getAsrCongratsSetting().r;
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), c2432709Yk);
            Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(id, i, 0, json);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(json, c2432709Yk, 16), 505), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(470), 505));
        }
    }

    public void setCommentControlSettingItemProvider(Function1<? super InterfaceC1950507dk, ? extends C18495076c> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.commentControlSettingProvider = provider;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.dismiss) {
            this.dismiss = true;
            reportSettingSubmit();
            updateAnchorAsrSwitch();
        }
    }

    public void open(FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open. source=");
        sb.append(this.source);
        ALogger.i("AnchorPublicScreenSettingDialog", StringBuilderCache.release(sb));
        try {
            if (!fm.isDestroyed() && !fm.isStateSaved()) {
                show(fm, "AnchorPublicScreenSettingDialog");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.anc70.anc71", "op", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("open AnchorPublicScreenSettingDialog failed", null, e);
        }
    }

    private final void initBasicSettings(Context context) {
        List<C1904307Re> basicSettings = getBasicSettings();
        RecyclerView recyclerView = this.rvBasicSettings;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvBasicSettings");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(C18495076c.class, getSimpleSettingItemBinder());
        this.basicSettingsAdapter = c849740XEz;
        c849740XEz.setItems(basicSettings);
        RecyclerView recyclerView3 = this.rvBasicSettings;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvBasicSettings");
            recyclerView3 = null;
        }
        C849740XEz c849740XEz2 = this.basicSettingsAdapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicSettingsAdapter");
            c849740XEz2 = null;
        }
        recyclerView3.setAdapter(c849740XEz2);
        if (basicSettings.isEmpty()) {
            TextView textView = this.basicSettingTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicSettingTitle");
                textView = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView);
            RecyclerView recyclerView4 = this.rvBasicSettings;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvBasicSettings");
            } else {
                recyclerView2 = recyclerView4;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView2);
            return;
        }
        TextView textView2 = this.basicSettingTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicSettingTitle");
            textView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(textView2);
        RecyclerView recyclerView5 = this.rvBasicSettings;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvBasicSettings");
        } else {
            recyclerView2 = recyclerView5;
        }
        UtilityKotlinExtentionsKt.LJIL(recyclerView2);
    }

    private final void initInteractivitySettings(Context context) {
        List<C1904307Re> interactivitySettings = getInteractivitySettings();
        RecyclerView recyclerView = this.rvInterActivitySettings;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(C18495076c.class, getSimpleSettingItemBinder());
        c849740XEz.LLLLJI(C1904207Rd.class, getSwitchSettingItemBinder());
        this.interactivitySettingsAdapter = c849740XEz;
        c849740XEz.setItems(interactivitySettings);
        RecyclerView recyclerView3 = this.rvInterActivitySettings;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
            recyclerView3 = null;
        }
        C849740XEz c849740XEz2 = this.interactivitySettingsAdapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsAdapter");
            c849740XEz2 = null;
        }
        recyclerView3.setAdapter(c849740XEz2);
        RecyclerView recyclerView4 = this.rvInterActivitySettings;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
            recyclerView4 = null;
        }
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(context, 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(C1621630sBy.LJ(R.color.__res_0x7f061e79));
        gradientDrawable.setSize(0, UtilityKotlinExtentionsKt.LJIIJ(1));
        dividerItemDecoration.setDrawable(gradientDrawable);
        recyclerView4.addItemDecoration(dividerItemDecoration);
        if (interactivitySettings.isEmpty()) {
            TextView textView = this.interactivitySettingsTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsTitle");
                textView = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView);
            RecyclerView recyclerView5 = this.rvInterActivitySettings;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
            } else {
                recyclerView2 = recyclerView5;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView2);
            return;
        }
        TextView textView2 = this.interactivitySettingsTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactivitySettingsTitle");
            textView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(textView2);
        RecyclerView recyclerView6 = this.rvInterActivitySettings;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInterActivitySettings");
        } else {
            recyclerView2 = recyclerView6;
        }
        UtilityKotlinExtentionsKt.LJIL(recyclerView2);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        LayoutParamExtensionsKt.LJIIJ(view2, UtilityKotlinExtentionsKt.LJIIJ(484));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initBasicSettings(context);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        initInteractivitySettings(context2);
        logShow();
        this.dismiss = false;
    }

    public AnchorPublicScreenSettingDialog(String source, LiveMode liveMode, Function0<Boolean> supportAsr) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(supportAsr, "supportAsr");
        this.source = source;
        this.liveMode = liveMode;
        this.supportAsr = supportAsr;
        this.heightAndTextSizeSettingItem$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 347));
        this.anchorAsrSetting$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 346));
        this.asrWelcomeSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(296));
        this.asrThanksSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(295));
        this.asrCongratsSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(294));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d37b2, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bqn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.basicSettingTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wmb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.rvBasicSettings = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l4w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.interactivitySettingsTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.woe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.rvInterActivitySettings = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
