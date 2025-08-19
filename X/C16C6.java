package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16C6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16C6 extends C16C8 implements ActivityResultListener, StatefulMethod {
    public CompletionBlock<C16CB> d;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        if (i == 1024) {
            CompletionBlock<C16CB> completionBlock = null;
            if (intent != null) {
                stringExtra = intent.getStringExtra("city_code");
            } else {
                stringExtra = null;
            }
            String str = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            if (intent == null || (stringExtra2 = intent.getStringExtra("city_name")) == null) {
                stringExtra2 = "";
            }
            if (intent == null || (stringExtra3 = intent.getStringExtra("l3_city_code")) == null) {
                stringExtra3 = "";
            }
            if (intent == null || (stringExtra4 = intent.getStringExtra("l3_city_name")) == null) {
                stringExtra4 = "";
            }
            if (intent != null && (stringExtra5 = intent.getStringExtra("l3_city_type")) != null) {
                str = stringExtra5;
            }
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            C16CB c16cb = (C16CB) XBridgeKTXKt.createXModel(C16CB.class);
            c16cb.setSelect_code(stringExtra);
            c16cb.setSelect_name(stringExtra2);
            c16cb.setCode(1);
            C16CC c16cc = (C16CC) XBridgeKTXKt.createXModel(C16CC.class);
            c16cc.setSelect_code(stringExtra);
            c16cc.setSelect_name(stringExtra2);
            c16cc.setSelect_l3_code(stringExtra3);
            c16cc.setSelect_l3_name(stringExtra4);
            c16cc.setSelect_l3_type(intOrNull);
            c16cb.setData(c16cc);
            CompletionBlock<C16CB> completionBlock2 = this.d;
            if (completionBlock2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                completionBlock = completionBlock2;
            }
            completionBlock.onRawSuccess(c16cb);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.16C7, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Context context;
        Activity activity;
        ContextProviderFactory contextProviderFactory;
        C16CD params = (C16CD) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (C1491220ond.LIZ()) {
            ?? r1 = new C16C8() { // from class: X.16C7
                @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                public final void release() {
                    HostServiceUtilsKt.LJIILL().LIZJ();
                    HostServiceUtilsKt.LJIILL().LIZIZ();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v12, types: [X.16C9] */
                @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                public final void handle(C16CD params2, final CompletionBlock<C16CB> callback2, XBridgePlatformType type2) {
                    Activity activity2;
                    Boolean boolValueOf;
                    Boolean boolValueOf2;
                    String custom_hint;
                    Boolean boolValueOf3;
                    ArrayList arrayList;
                    List<C16CE> quick_access_list;
                    Intrinsics.checkNotNullParameter(params2, "params");
                    Intrinsics.checkNotNullParameter(callback2, "callback");
                    Intrinsics.checkNotNullParameter(type2, "type");
                    Context contextLIZ = C1493410orA.LIZ(getContextProviderFactory());
                    Number channel_type = null;
                    if ((contextLIZ instanceof Activity) && (activity2 = (Activity) contextLIZ) != null) {
                        HostServiceUtilsKt.LJIILL().LIZJ();
                        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                        C16CA custom_style = params2.getCustom_style();
                        if (custom_style != null) {
                            boolValueOf = Boolean.valueOf(custom_style.getHide_history());
                        } else {
                            boolValueOf = null;
                        }
                        C16CA custom_style2 = params2.getCustom_style();
                        if (custom_style2 != null) {
                            boolValueOf2 = Boolean.valueOf(custom_style2.getHide_hot_city());
                        } else {
                            boolValueOf2 = null;
                        }
                        C16CA custom_style3 = params2.getCustom_style();
                        if (custom_style3 != null) {
                            custom_hint = custom_style3.getCustom_hint();
                        } else {
                            custom_hint = null;
                        }
                        C16CA custom_style4 = params2.getCustom_style();
                        if (custom_style4 != null) {
                            boolValueOf3 = Boolean.valueOf(custom_style4.getOnly_show_l2());
                        } else {
                            boolValueOf3 = null;
                        }
                        C16CA custom_style5 = params2.getCustom_style();
                        if (custom_style5 != null && (quick_access_list = custom_style5.getQuick_access_list()) != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(quick_access_list, 10));
                            for (C16CE c16ce : quick_access_list) {
                                arrayList.add(new Object(c16ce.getName(), c16ce.getCode()) { // from class: X.01Vj
                                    public final String LIZ;
                                    public final String LIZIZ;

                                    public final Object[] LIZ() {
                                        return new Object[]{this.LIZ, this.LIZIZ};
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (obj instanceof C386401Vj) {
                                            return CheckNpe.checkEqual(((C386401Vj) obj).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("SaasOpenCityPanelQuickAccessList:%s,%s", LIZ());
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        Intrinsics.checkNotNullParameter(code, "code");
                                        this.LIZ = name;
                                        this.LIZIZ = code;
                                    }
                                });
                            }
                        } else {
                            arrayList = null;
                        }
                        C16CA custom_style6 = params2.getCustom_style();
                        if (custom_style6 != null) {
                            channel_type = custom_style6.getChannel_type();
                        }
                        interfaceC207658167pLJIILL.LJ(activity2, new C20549715Mm(new C0UTW(boolValueOf, boolValueOf2, custom_hint, boolValueOf3, arrayList, channel_type)), new InterfaceC20549815Mn() { // from class: X.16C9
                            @Override // X.InterfaceC20549815Mn
                            public final void LIZ(Integer num, String str, String str2, String str3, String str4) {
                                C16CB c16cb = (C16CB) XBridgeKTXKt.createXModel(C16CB.class);
                                c16cb.setSelect_code(str);
                                c16cb.setSelect_name(str2);
                                c16cb.setCode(1);
                                C16CC c16cc = (C16CC) XBridgeKTXKt.createXModel(C16CC.class);
                                c16cc.setSelect_code(str);
                                c16cc.setSelect_name(str2);
                                c16cc.setSelect_l3_code(str3);
                                c16cc.setSelect_l3_name(str4);
                                c16cc.setSelect_l3_type(num);
                                c16cb.setData(c16cc);
                                callback2.onRawSuccess(c16cb);
                            }
                        });
                    }
                }
            };
            r1.setProviderFactory(getContextProviderFactory());
            r1.handle(params, callback, type);
            return;
        }
        this.d = callback;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
            if (contextProviderFactory3 != null) {
                context = (Context) contextProviderFactory3.provideInstance(Context.class);
            } else {
                context = null;
            }
        }
        if (!(context instanceof Activity) || (activity = (Activity) context) == 0) {
            return;
        }
        if (activity instanceof IActivityResult) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.IActivityResult");
            ((IActivityResult) activity).setActivityResultListener(this);
        } else if (activity instanceof C14RO) {
            Object baseContext = activity.getBaseContext();
            if (baseContext instanceof IActivityResult) {
                ((IActivityResult) baseContext).setActivityResultListener(this);
            }
        }
        C16CA custom_style = params.getCustom_style();
        if (custom_style != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//nearby/select/nearby");
            smartRouteBuildRoute.withParam("enter_from", "open_city_panel_bridge");
            smartRouteBuildRoute.withParam("custom_style", true);
            smartRouteBuildRoute.withParam("hide_history", custom_style.getHide_history());
            smartRouteBuildRoute.withParam("hide_hot_city", custom_style.getHide_hot_city());
            if (custom_style.getCustom_hint() != null) {
                smartRouteBuildRoute.withParam("custom_hint", custom_style.getCustom_hint());
            }
            smartRouteBuildRoute.withParam("only_show_l2", custom_style.getOnly_show_l2());
            Number channel_type = custom_style.getChannel_type();
            if (channel_type == null) {
                channel_type = 0;
            }
            smartRouteBuildRoute.withParam("channel_type", channel_type);
            if (custom_style.getQuick_access_list() != null && (!r0.isEmpty())) {
                ArrayList<String> arrayList = new ArrayList<>();
                List<C16CE> quick_access_list = custom_style.getQuick_access_list();
                if (quick_access_list != null) {
                    Iterator<T> it = quick_access_list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((XBaseModel) it.next()).toJSON()));
                    }
                }
                smartRouteBuildRoute.withParamStringList("quick_access_list", arrayList);
            }
            Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
            Intrinsics.checkNotNullExpressionValue(intentBuildIntent, "buildIntent(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent, 1024);
            return;
        }
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, "//nearby/select/nearby");
        smartRouteBuildRoute2.withParam("enter_from", "leaderboard");
        Intent intentBuildIntent2 = smartRouteBuildRoute2.buildIntent();
        Intrinsics.checkNotNullExpressionValue(intentBuildIntent2, "buildIntent(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent2, 1024);
    }
}
