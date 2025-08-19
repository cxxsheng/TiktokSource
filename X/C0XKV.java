package X;

import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0XKV, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XKV extends RecyclerView.ViewHolder {
    public final Context a;
    public final DmtStatusView b;
    public final DmtStatusView.Builder c;
    public C0XKX d;

    public int h2() {
        C0XKX c0xkx = this.d;
        Intrinsics.checkNotNull(c0xkx);
        int i = c0xkx.LIZ;
        if (i != 7) {
            if (i != 8) {
                return R.string.__res_0x7f113230;
            }
            C0XKX c0xkx2 = this.d;
            Intrinsics.checkNotNull(c0xkx2);
            if (c0xkx2.LIZIZ) {
                return R.string.__res_0x7f11322e;
            }
            return R.string.__res_0x7f113273;
        }
        C0XKX c0xkx3 = this.d;
        Intrinsics.checkNotNull(c0xkx3);
        if (c0xkx3.LIZIZ) {
            return R.string.__res_0x7f113230;
        }
        return R.string.__res_0x7f113271;
    }

    public int i2() {
        C0XKX c0xkx = this.d;
        Intrinsics.checkNotNull(c0xkx);
        int i = c0xkx.LIZ;
        if (i != 7) {
            if (i != 8) {
                return R.string.__res_0x7f11322f;
            }
            C0XKX c0xkx2 = this.d;
            Intrinsics.checkNotNull(c0xkx2);
            if (c0xkx2.LIZIZ) {
                return R.string.__res_0x7f11322d;
            }
            return R.string.__res_0x7f113272;
        }
        C0XKX c0xkx3 = this.d;
        Intrinsics.checkNotNull(c0xkx3);
        if (c0xkx3.LIZIZ) {
            return R.string.__res_0x7f11322f;
        }
        return R.string.__res_0x7f113270;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XKV(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b34, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = context;
        this.b = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        this.c = builderCreateDefaultBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, kotlin.Unit] */
    public final void j2(C0XKX item) {
        int i;
        String str;
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        this.d = item;
        boolean z = false;
        switch (item.LIZ) {
            case 7:
            case 8:
                if (StringsKt__StringsKt.isBlank(item.LIZJ)) {
                    Context context = this.a;
                    String string = context.getString(i2());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = this.a.getString(h2());
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    viewLIZIZ = C2191608bX.LIZIZ(context, R.drawable.__res_0x7f083486, string, string2, null);
                } else {
                    Context context2 = this.a;
                    String string3 = context2.getString(R.string.__res_0x7f11b658);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    viewLIZIZ = C2191608bX.LIZIZ(context2, R.drawable.__res_0x7f083477, string3, item.LIZJ, null);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                this.c.setEmptyView(viewLIZIZ);
                break;
            case 9:
            case 10:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2be4, null, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4__res_0x7f0a0537), new ACListenerS33S0200000_20(this, item, 58));
                this.c.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                DmtStatusView dmtStatusView = this.b;
                ViewGroup.LayoutParams layoutParams = dmtStatusView.getLayoutParams();
                layoutParams.height = DuxUnitExtensionKt.dp2px(155);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, layoutParams);
                break;
            case 11:
            case 12:
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = Integer.valueOf(R.layout.__res_0x7f0d442d);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), ((Number) callScope2.getCallResult().value).intValue(), null, false);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.title)).setText(item.LIZJ);
                this.c.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                CallScope callScope3 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope3.getHasMatched()) {
                    callScope3.getCallResult().value = Boolean.FALSE;
                }
                if (((Boolean) callScope3.getCallResult().value).booleanValue()) {
                    ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
                    layoutParams2.height = (int) UIUtils.dip2Px(this.a, 100.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.pwh);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        if (item.LIZ == 12) {
                            z = true;
                        }
                        booleanRef.element = z;
                        Map<Integer, String> map = C19460310y6.LIZ;
                        if (z) {
                            str = "follow";
                        } else {
                            str = "fans";
                        }
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("page_name", str);
                        eventMapBuilder.appendParam("status", "2");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_list_load_more_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobLoadMoreBtnShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(booleanRef, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 59));
                        break;
                    }
                } else {
                    DmtStatusView dmtStatusView2 = this.b;
                    ViewGroup.LayoutParams layoutParams3 = dmtStatusView2.getLayoutParams();
                    layoutParams3.height = DuxUnitExtensionKt.dp2px(54);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView2, layoutParams3);
                    break;
                }
                break;
            case 15:
                i = R.string.__res_0x7f1132b9;
                Context context3 = this.a;
                String string4 = context3.getString(i);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                this.c.setEmptyView(C2191608bX.LIZIZ(context3, R.drawable.__res_0x7f083477, string4, item.LIZJ, null));
                DmtStatusView dmtStatusView3 = this.b;
                ViewGroup.LayoutParams layoutParams4 = dmtStatusView3.getLayoutParams();
                layoutParams4.height = DuxUnitExtensionKt.dp2px(169);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView3, layoutParams4);
                break;
            case 16:
                i = R.string.__res_0x7f1132a5;
                Context context32 = this.a;
                String string42 = context32.getString(i);
                Intrinsics.checkNotNullExpressionValue(string42, "getString(...)");
                this.c.setEmptyView(C2191608bX.LIZIZ(context32, R.drawable.__res_0x7f083477, string42, item.LIZJ, null));
                DmtStatusView dmtStatusView32 = this.b;
                ViewGroup.LayoutParams layoutParams42 = dmtStatusView32.getLayoutParams();
                layoutParams42.height = DuxUnitExtensionKt.dp2px(169);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView32, layoutParams42);
                break;
        }
        this.b.setBuilder(this.c);
        this.b.reset();
        this.b.showEmpty();
    }
}
