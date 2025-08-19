package com.bytedance.android.livesdk.gift.platform.core.ui.configuration;

import X.C06SV;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1641980sin;
import X.C1646180spZ;
import X.C1650630swk;
import X.C17OZ;
import X.C17PB;
import X.C17PE;
import X.C17PG;
import X.C17PJ;
import X.InterfaceC1461790o2A;
import X.InterfaceC20867216eR;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel.GiftEffectConfigurationViewModelForAnchor;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftEffectConfigurationDialog extends LiveDialogFragment {
    public static final C1646180spZ Companion = new Object() { // from class: X.0spZ
    };
    public final float DIALOG_HEIGHT;
    public final GiftEffectConfigurationDialog$adapter$1 adapter;
    public ImageView backButton;
    public LinearLayout containerView;
    public final Context hostContext;
    public final boolean isAnchor;
    public final boolean isBeforeLive;
    public ListView itemList;
    public C17PG itemsLoader;
    public TextView mainTitleView;
    public View rootView;
    public GiftEffectConfigurationViewModelForAnchor viewModel;

    private final void initBottomDialogStyle() {
        Window window;
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.17PH
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    private final void initViews() {
        LinearLayout linearLayout;
        TextView textView;
        ImageView imageView;
        ListView listView;
        View view = this.rootView;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jzn);
        } else {
            linearLayout = null;
        }
        this.containerView = linearLayout;
        View view2 = this.rootView;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jzs);
        } else {
            textView = null;
        }
        this.mainTitleView = textView;
        View view3 = this.rootView;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.anp);
        } else {
            imageView = null;
        }
        this.backButton = imageView;
        View view4 = this.rootView;
        if (view4 != null) {
            listView = (ListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.jzr);
        } else {
            listView = null;
        }
        this.itemList = listView;
        LinearLayout linearLayout2 = this.containerView;
        if (linearLayout2 != null) {
            LayoutParamExtensionsKt.LJIIJ(linearLayout2, (int) C06SV.LIZ(this.hostContext, this.DIALOG_HEIGHT));
            linearLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        TextView textView2 = this.mainTitleView;
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            textView2.setTextSize(0, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b41));
            textView2.setText(R.string.__res_0x7f119940);
        }
        ImageView imageView2 = this.backButton;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS43S0100000_6(this, 269));
        }
        ListView listView2 = this.itemList;
        if (listView2 != null) {
            listView2.setDivider(null);
            listView2.setClickable(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView2, null);
            listView2.setAdapter((ListAdapter) this.adapter);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initBottomDialogStyle();
        initViews();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
    }

    @JvmStatic
    public static final GiftEffectConfigurationDialog newInstance(Context context, boolean z, boolean z2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return new GiftEffectConfigurationDialog(context, z, z2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.livesdk.gift.platform.core.ui.configuration.GiftEffectConfigurationDialog$adapter$1] */
    public GiftEffectConfigurationDialog(Context hostContext, boolean z, boolean z2) {
        C17PG c17pb;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.hostContext = hostContext;
        this.isAnchor = z;
        this.isBeforeLive = z2;
        if (z) {
            c17pb = new C17PJ(hostContext);
        } else {
            c17pb = new C17PB(hostContext);
        }
        this.itemsLoader = c17pb;
        this.DIALOG_HEIGHT = 321.0f;
        this.adapter = new BaseAdapter(this) { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.configuration.GiftEffectConfigurationDialog$adapter$1
            public final List<C17PE> a;
            public final Lazy b;

            @Override // android.widget.Adapter
            public final long getItemId(int i) {
                return i;
            }

            @Override // android.widget.Adapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // android.widget.Adapter
            public final Object getItem(int i) {
                return this.a.get(i);
            }

            {
                List<C17PE> listLIZ;
                C17PG c17pg = this.itemsLoader;
                this.a = (c17pg == null || (listLIZ = c17pg.LIZ()) == null) ? CollectionsKt__CollectionsKt.emptyList() : listLIZ;
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 82));
            }

            @Override // android.widget.Adapter
            public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
                if (view == null) {
                    view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.b.getValue(), R.layout.__res_0x7f0d3817, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
                }
                final C17PE c17pe = this.a.get(i);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jzq);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lvh);
                final Switch r2 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jzo);
                textView.setText(c17pe.LIZ);
                if (c17pe.LJFF.length() > 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(c17pe.LJFF);
                }
                if (c17pe.LIZLLL) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(c17pe, 712));
                } else {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r2, null);
                Function1<Switch, Unit> function1 = c17pe.LIZIZ;
                Intrinsics.checkNotNull(r2);
                function1.invoke(r2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r2, new CompoundButton.OnCheckedChangeListener() { // from class: X.17PF
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        if (compoundButton.isPressed()) {
                            Function1<Switch, Unit> function12 = c17pe.LIZJ;
                            Switch r0 = r2;
                            Intrinsics.checkNotNull(r0);
                            function12.invoke(r0);
                        }
                    }
                });
                r2.setTrackDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866da));
                return view;
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Object objLJFF;
        boolean zLIZIZ;
        String str;
        String str2;
        GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3816, viewGroup, false);
        if (this.isAnchor) {
            this.viewModel = (GiftEffectConfigurationViewModelForAnchor) ViewModelProviders.of(this).get(GiftEffectConfigurationViewModelForAnchor.class);
        } else {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
            } else {
                objLJFF = null;
            }
            GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
            boolean zLIZ = true;
            if (giftRoomEffectSwitchService != null) {
                zLIZIZ = giftRoomEffectSwitchService.LIZIZ();
                zLIZ = giftRoomEffectSwitchService.LIZ();
            } else {
                zLIZIZ = true;
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            C17OZ.LIZ(c1148580fsz);
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            String str3 = "open";
            if (zLIZIZ) {
                str = "open";
            } else {
                str = "close";
            }
            c1148680ft9.LIZ("gift_effect_status", str);
            if (!zLIZ) {
                str3 = "close";
            }
            c1148680ft9.LIZ("gift_voice_status", str3);
            if (C1641980sin.LJII()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c1148680ft9.LIZ("is_anchor", str2);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_audience_gift_effects_setting_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor2 = this.viewModel;
        if (giftEffectConfigurationViewModelForAnchor2 != null) {
            giftEffectConfigurationViewModelForAnchor2.f = this.isBeforeLive;
        }
        this.itemsLoader.LIZIZ(giftEffectConfigurationViewModelForAnchor2);
        if (this.isAnchor) {
            GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor3 = this.viewModel;
            if (giftEffectConfigurationViewModelForAnchor3 != null) {
                giftEffectConfigurationViewModelForAnchor3.fl1();
            }
            if (!this.isBeforeLive && (giftEffectConfigurationViewModelForAnchor = this.viewModel) != null) {
                giftEffectConfigurationViewModelForAnchor.Zk1();
            }
            GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor4 = this.viewModel;
            if (giftEffectConfigurationViewModelForAnchor4 != null) {
                giftEffectConfigurationViewModelForAnchor4.al1();
            }
        }
        return this.rootView;
    }
}
