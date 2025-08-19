package X;

import X.C0XNL;
import X.C1027390cjW;
import X.C1033470ctK;
import X.C20626615gj;
import X.C20626915gm;
import X.C20627315gq;
import X.C20627515gs;
import X.InterfaceC20626815gl;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS54S0200000_42;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.plugin.ECEntryType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.util.IESUIUtils;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGrouponInfo;
import com.ss.android.ugc.aweme.commerce.sdk.collection.WillingListItemTag;
import com.ss.android.ugc.aweme.commerce.sdk.widget.PriceTextView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.15gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20626915gm extends JediSimpleViewHolder<CollectionGood> {
    public final View a;
    public final String b;
    public final FragmentManager c;
    public final InterfaceC20626815gl d;
    public final Set<CollectionGood> e;
    public final String f;
    public final Fragment g;
    public final TextView h;
    public final PriceTextView i;
    public final TextView j;
    public final TextView k;
    public final AnimatedImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f4198m;
    public final ConstraintLayout n;
    public final DmtTextView o;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        super.attachToWindow();
        BstSDK.INSTANCE.autoShowTrack(i2("show_product"));
    }

    public final String j2() {
        String str = this.b;
        if (str != null && str.length() != 0) {
            Intrinsics.areEqual(this.b, "personal_homepage");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c5776.d45477");
        sb.append("_i");
        sb.append(getItemPosition() + 1);
        return StringBuilderCache.release(sb);
    }

    public final void h2(int i) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.n);
        if (i != 2) {
            if (i == 3) {
                constraintSet.setVerticalChainStyle(R.id.d7i, 1);
                constraintSet.connect(R.id.d7v, 4, R.id.j6n, 4);
            }
        } else {
            constraintSet.setVerticalChainStyle(R.id.d7i, 0);
            constraintSet.connect(R.id.d7v, 4, R.id.d7d, 4);
        }
        constraintSet.applyTo(this.n);
    }

    public final BstItem i2(String str) {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        final BstItemBuilder bstItemBuilder = new BstItemBuilder(itemView);
        bstItemBuilder.setBtm(j2());
        bstItemBuilder.setEvent(str);
        bstItemBuilder.setUniqueKey(getItem());
        bstItemBuilder.setReporter(new IBstReporter() { // from class: X.15gp
            @Override // com.bytedance.android.bst.api.IBstReporter
            public final void report(String eventName, Map<Object, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C20626915gm c20626915gm = this.LIZ;
                String str2 = c20626915gm.b;
                String itemId = ((CollectionGood) c20626915gm.getItem()).getItemId();
                Integer itemType = ((CollectionGood) this.LIZ.getItem()).getItemType();
                Boolean boolValueOf = Boolean.valueOf(((CollectionGood) this.LIZ.getItem()).getOnSale());
                Integer itemStatus = ((CollectionGood) this.LIZ.getItem()).getItemStatus();
                String strJ2 = this.LIZ.j2();
                PageFinder pageFinderVia = PageFinder.via(bstItemBuilder.LJIIIIZZ);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                C20626615gj.LIZJ(eventName, str2, itemId, itemType, boolValueOf, itemStatus, strJ2, pageFinderVia, "", "", null, "", params);
            }
        });
        return bstItemBuilder.build();
    }

    /* JADX WARN: Type inference failed for: r0v112, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, kotlin.Unit] */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(CollectionGood collectionGood) {
        String grouponTag;
        String grouponTag2;
        UrlModel cover;
        String title;
        String favoriteTag;
        int iIntValue;
        Integer actualAmount;
        Integer originAmount;
        int iIntValue2;
        long jLongValue;
        Long count;
        String title2;
        long jLongValue2;
        int iIntValue3;
        final CollectionGood item = collectionGood;
        Intrinsics.checkNotNullParameter(item, "item");
        this.o.setVisibility(8);
        if (TiktokSkinHelper.isNightMode()) {
            this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1A1A1A"));
            this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
        }
        Integer itemType = item.getItemType();
        String strRelease = "";
        if (itemType != null) {
            if (itemType.intValue() == 1) {
                TextView textView = this.h;
                String title3 = item.getTitle();
                if (title3 != null) {
                    strRelease = title3;
                }
                textView.setText(strRelease);
                h2(3);
                this.i.setVisibility(0);
                this.j.setVisibility(8);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    PriceTextView priceTextView = this.i;
                    Integer price = item.getPrice();
                    if (price != null) {
                        iIntValue3 = price.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    Context context = this.i.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    priceTextView.LIZ(iIntValue3, C1392005Qd.LIZ(context, R.color.__res_0x7f060156));
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                TextView textView2 = this.k;
                Context context2 = textView2.getContext();
                Object[] objArr = new Object[1];
                Long favoriteCount = item.getFavoriteCount();
                if (favoriteCount != null) {
                    jLongValue2 = favoriteCount.longValue();
                } else {
                    jLongValue2 = 0;
                }
                String displayCount = IESUIUtils.getDisplayCount(jLongValue2, "w");
                Intrinsics.checkNotNullExpressionValue(displayCount, "getDisplayCount(...)");
                objArr[0] = displayCount;
                textView2.setText(context2.getString(R.string.__res_0x7f1115d7, objArr));
                this.f4198m.setVisibility(0);
                TextView textView3 = this.f4198m;
                textView3.setText(textView3.getContext().getString(R.string.__res_0x7f113795));
                cover = item.getCover();
                if (cover == null) {
                    cover = new UrlModel();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$2.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$2 collectionGoodListAdapter$CollectionGoodViewHolder$onBind$2, View view) {
                        String simpleName;
                        collectionGoodListAdapter$CollectionGoodViewHolder$onBind$2.getClass();
                        C20626615gj.LIZ(item.getPromotionId());
                        BstSDK.INSTANCE.clickTrack(this.i2("click_product"));
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            CollectionGood collectionGood2 = item;
                            C20626915gm c20626915gm = this;
                            if (C1027390cjW.LJ(collectionGood2.getMetaParam()) == null) {
                                new JSONObject();
                            }
                            C1033470ctK c1033470ctK = new C1033470ctK(ECEntryType.ON_CLICK_EVENT, "collection_goods", "click_collection_card", 24);
                            ECSdk eCSdk = ECSdk.INSTANCE;
                            ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42(collectionGood2, c20626915gm, 21);
                            eCSdk.getClass();
                            ECSdk.LIZ(currentActivity, c1033470ctK, aLambdaS567S0200000_42);
                        }
                        C20626915gm c20626915gm2 = this;
                        InterfaceC20626815gl interfaceC20626815gl = c20626915gm2.d;
                        c20626915gm2.getItemPosition();
                        interfaceC20626815gl.LIZIZ();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(collectionGoodListAdapter$CollectionGoodViewHolder$onBind$2.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$2", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else if (itemType != null) {
                if (itemType.intValue() == 2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS53S0100000_16(this, 45));
                    return;
                }
                if (itemType.intValue() != 3 && itemType.intValue() != 4) {
                    if (itemType.intValue() == 5) {
                        TextView textView4 = this.h;
                        WillingListItemTag tagInfo = item.getTagInfo();
                        if (tagInfo != null && (title2 = tagInfo.getTitle()) != null) {
                            strRelease = title2;
                        }
                        textView4.setText(strRelease);
                        TextView textView5 = this.k;
                        Context context3 = textView5.getContext();
                        Object[] objArr2 = new Object[1];
                        WillingListItemTag tagInfo2 = item.getTagInfo();
                        if (tagInfo2 != null && (count = tagInfo2.getCount()) != null) {
                            jLongValue = count.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String displayCount2 = IESUIUtils.getDisplayCount(jLongValue, "w");
                        Intrinsics.checkNotNullExpressionValue(displayCount2, "getDisplayCount(...)");
                        objArr2[0] = displayCount2;
                        textView5.setText(context3.getString(R.string.__res_0x7f11175e, objArr2));
                        this.i.setVisibility(8);
                        this.j.setVisibility(8);
                        h2(2);
                        this.f4198m.setVisibility(0);
                        TextView textView6 = this.f4198m;
                        textView6.setText(textView6.getContext().getString(R.string.__res_0x7f111905));
                        WillingListItemTag tagInfo3 = item.getTagInfo();
                        if (tagInfo3 == null || (cover = tagInfo3.getCover()) == null) {
                            cover = new UrlModel();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS54S0200000_42(item, this, 26));
                    }
                } else {
                    h2(3);
                    this.i.setVisibility(0);
                    this.j.setVisibility(0);
                    this.f4198m.setVisibility(0);
                    CollectionGrouponInfo grouponInfo = item.getGrouponInfo();
                    if (grouponInfo != null) {
                        grouponTag = grouponInfo.getGrouponTag();
                    } else {
                        grouponTag = null;
                    }
                    if (TextUtils.isEmpty(grouponTag)) {
                        this.o.setVisibility(8);
                    } else {
                        this.o.setVisibility(0);
                        DmtTextView dmtTextView = this.o;
                        CollectionGrouponInfo grouponInfo2 = item.getGrouponInfo();
                        if (grouponInfo2 != null) {
                            grouponTag2 = grouponInfo2.getGrouponTag();
                        } else {
                            grouponTag2 = null;
                        }
                        dmtTextView.setText(grouponTag2);
                    }
                    CollectionGrouponInfo grouponInfo3 = item.getGrouponInfo();
                    if (grouponInfo3 != null) {
                        cover = grouponInfo3.getCover();
                    } else {
                        cover = null;
                    }
                    TextView textView7 = this.h;
                    CollectionGrouponInfo grouponInfo4 = item.getGrouponInfo();
                    if (grouponInfo4 != null) {
                        title = grouponInfo4.getTitle();
                    } else {
                        title = null;
                    }
                    textView7.setText(title);
                    TextView textView8 = this.f4198m;
                    textView8.setText(textView8.getContext().getString(R.string.__res_0x7f1117d7));
                    TextView textView9 = this.j;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 165);
                    Context context4 = this.j.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    CollectionGrouponInfo grouponInfo5 = item.getGrouponInfo();
                    if (grouponInfo5 != null && (originAmount = grouponInfo5.getOriginAmount()) != null && (iIntValue2 = originAmount.intValue()) != 0) {
                        String string = context4.getString(R.string.__res_0x7f1117d1, Float.valueOf(iIntValue2 / 100.0f));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        try {
                            String[] strArr = (String[]) new Regex("[.]").split(string, 0).toArray(new String[0]);
                            if (TextUtils.equals(strArr[1], "00")) {
                                strRelease = strArr[0];
                            } else if (StringsKt__StringsJVMKt.endsWith$default(strArr[1], "0", false, 2, null)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strArr[0]);
                                sb2.append('.');
                                sb2.append((Object) strArr[1].subSequence(0, 2));
                                strRelease = StringBuilderCache.release(sb2);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(strArr[0]);
                                sb3.append('.');
                                sb3.append(strArr[1]);
                                strRelease = StringBuilderCache.release(sb3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.col22", "gegroripri1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    sb.append(strRelease);
                    textView9.setText(StringBuilderCache.release(sb));
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        CallResult callResult2 = callScope2.getCallResult();
                        PriceTextView priceTextView2 = this.i;
                        CollectionGrouponInfo grouponInfo6 = item.getGrouponInfo();
                        if (grouponInfo6 != null && (actualAmount = grouponInfo6.getActualAmount()) != null) {
                            iIntValue = actualAmount.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Context context5 = this.i.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        priceTextView2.LIZ(iIntValue, C1392005Qd.LIZ(context5, R.color.__res_0x7f060156));
                        callResult2.value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    TextView textView10 = this.k;
                    CollectionGrouponInfo grouponInfo7 = item.getGrouponInfo();
                    if (grouponInfo7 != null) {
                        favoriteTag = grouponInfo7.getFavoriteTag();
                    } else {
                        favoriteTag = null;
                    }
                    textView10.setText(favoriteTag);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS54S0200000_42(item, this, 25));
                    if (cover != null) {
                    }
                }
            }
            Integer width = cover.getWidth();
            if (width != null && width.intValue() == 0) {
                cover.setWidth(100);
            }
            Integer height = cover.getHeight();
            if (height != null && height.intValue() == 0) {
                cover.setHeight(100);
            }
            List<String> urlList = cover.getUrlList();
            if (urlList != null && !urlList.isEmpty()) {
                FrescoHelper.LJIIJJI(cover, this.l);
            } else {
                this.l.setController(null);
            }
        }
        C1271880j5r.LIZIZ().LJI(item.getAuthorId(), item.getSecAuthorId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.a, new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$8.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$8 collectionGoodListAdapter$CollectionGoodViewHolder$onBind$8, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(System.currentTimeMillis());
                        sb4.append(",3,");
                        sb4.append(collectionGoodListAdapter$CollectionGoodViewHolder$onBind$8.toString());
                        sb4.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb4.append(simpleName);
                        sb4.append(',');
                        sb4.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb4.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$8", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolder$onBind$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C20626915gm c20626915gm = this;
                boolean z = false;
                z = false;
                int iIntValue4 = 0;
                if (c20626915gm.c != null && (TextUtils.isEmpty(c20626915gm.f) || Intrinsics.areEqual(this.f, AccountService.LIZLLL().userService().getCurUserId()))) {
                    C20627315gq c20627315gq = CancelCollectFragment.Companion;
                    FragmentManager fragmentManager = this.c;
                    Integer itemType2 = item.getItemType();
                    if (itemType2 != null) {
                        iIntValue4 = itemType2.intValue();
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue4);
                    String itemId = item.getItemId();
                    Integer itemStatus = item.getItemStatus();
                    Boolean boolValueOf = Boolean.valueOf(item.getOnSale());
                    String promotionId = item.getPromotionId();
                    String authorId = item.getAuthorId();
                    String secAuthorId = item.getSecAuthorId();
                    String metaParam = item.getMetaParam();
                    String productId = item.getProductId();
                    C20626915gm c20626915gm2 = this;
                    C20627515gs c20627515gs = new C20627515gs(numValueOf, itemId, itemStatus, boolValueOf, promotionId, authorId, secAuthorId, 2, metaParam, productId, c20626915gm2.b);
                    ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(c20626915gm2, 171);
                    c20627315gq.getClass();
                    C20627315gq.LIZ(fragmentManager, c20627515gs, aLambdaS926S0100000_42);
                    z = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                if (boolValueOf2 != null) {
                    return boolValueOf2.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final String k2(View view, BcmParams bcmParams) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strJ2 = j2();
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        if (bcmParams == null) {
            bcmParams = new BcmParams();
        }
        bcmParams.put("bst_group_type", "product");
        return btmSDK.createJumpSourceBtmToken(strJ2, pageFinderVia, bcmParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20626915gm(View view, String str, FragmentManager fragmentManager, InterfaceC20626815gl listener, Set<CollectionGood> emittedProductIds, String str2, Fragment fragment) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(emittedProductIds, "emittedProductIds");
        this.a = view;
        this.b = str;
        this.c = fragmentManager;
        this.d = listener;
        this.e = emittedProductIds;
        this.f = str2;
        this.g = fragment;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7h);
        this.i = (PriceTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7g);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sq1);
        textView.setPaintFlags(textView.getPaintFlags() | 16);
        this.j = textView;
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7d);
        this.l = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7e);
        this.f4198m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7v);
        this.n = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5af_res_0x7f0acb0c);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6m);
    }
}
