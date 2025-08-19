package X;

import X.C0XNL;
import X.C1033470ctK;
import X.C20626615gj;
import X.C20627015gn;
import X.C20627315gq;
import X.C20627515gs;
import X.InterfaceC20626815gl;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS54S0200000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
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
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.util.IESUIUtils;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGrouponInfo;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionStatus;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment;
import com.ss.android.ugc.aweme.commerce.sdk.collection.ProductSell;
import com.ss.android.ugc.aweme.commerce.sdk.collection.ProductSellPoints;
import com.ss.android.ugc.aweme.commerce.sdk.collection.TxtModel;
import com.ss.android.ugc.aweme.commerce.sdk.collection.WillingListItemTag;
import com.ss.android.ugc.aweme.commerce.sdk.widget.PriceTextView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.15gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20627015gn extends JediSimpleViewHolder<CollectionGood> {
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
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final AnimatedImageView f4199m;
    public final TextView n;
    public final ConstraintLayout o;
    public final DmtTextView p;
    public final DmtTextView q;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        super.attachToWindow();
        BstSDK.INSTANCE.autoShowTrack(h2("show_product"));
    }

    public final String i2() {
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

    public final BstItem h2(String str) {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        final BstItemBuilder bstItemBuilder = new BstItemBuilder(itemView);
        bstItemBuilder.setBtm(i2());
        bstItemBuilder.setEvent(str);
        Object readProductId = ((CollectionGood) getItem()).getReadProductId();
        if (readProductId == null) {
            CollectionGrouponInfo grouponInfo = ((CollectionGood) getItem()).getGrouponInfo();
            if (grouponInfo != null) {
                readProductId = grouponInfo.getGrouponId();
            } else {
                readProductId = null;
            }
        }
        bstItemBuilder.setUniqueKey(readProductId);
        bstItemBuilder.setReporter(new IBstReporter() { // from class: X.15go
            @Override // com.bytedance.android.bst.api.IBstReporter
            public final void report(String eventName, Map<Object, ? extends Object> params) {
                String purchaseReason;
                String string;
                Integer sellNum;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C20627015gn c20627015gn = this.LIZ;
                String str2 = c20627015gn.b;
                String itemId = ((CollectionGood) c20627015gn.getItem()).getItemId();
                Integer itemType = ((CollectionGood) this.LIZ.getItem()).getItemType();
                Boolean boolValueOf = Boolean.valueOf(((CollectionGood) this.LIZ.getItem()).getOnSale());
                Integer itemStatus = ((CollectionGood) this.LIZ.getItem()).getItemStatus();
                String strI2 = this.LIZ.i2();
                PageFinder pageFinderVia = PageFinder.via(bstItemBuilder.LJIIIIZZ);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String readProductId2 = ((CollectionGood) this.LIZ.getItem()).getReadProductId();
                if (readProductId2 == null) {
                    readProductId2 = "";
                }
                CollectionStatus productStatus = ((CollectionGood) this.LIZ.getItem()).getProductStatus();
                if (productStatus == null || (purchaseReason = productStatus.getPurchaseReason()) == null) {
                    purchaseReason = "";
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = ((CollectionGood) this.LIZ.getItem()).getProductSellPoints().iterator();
                while (it.hasNext()) {
                    arrayList.add(((ProductSellPoints) it.next()).getSellPointId());
                }
                ProductSell productSell = ((CollectionGood) this.LIZ.getItem()).getProductSell();
                if (productSell == null || (sellNum = productSell.getSellNum()) == null || (string = sellNum.toString()) == null) {
                    string = "";
                }
                C20626615gj.LIZJ(eventName, str2, itemId, itemType, boolValueOf, itemStatus, strI2, pageFinderVia, readProductId2, purchaseReason, arrayList, string, params);
            }
        });
        return bstItemBuilder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8, types: [T, android.graphics.Paint, android.text.TextPaint] */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(CollectionGood collectionGood) {
        boolean z;
        boolean purchaseStatus;
        String purchaseReason;
        String purchaseReason2;
        GoodsCollectFragment goodsCollectFragment;
        UrlModel cover;
        String title;
        String favoriteTag;
        Integer originAmount;
        int iIntValue;
        int iIntValue2;
        Integer actualAmount;
        long jLongValue;
        Long count;
        Long count2;
        String title2;
        Integer sellNum;
        String sellTxt;
        int iIntValue3;
        boolean z2;
        List<String> urlList;
        Bundle arguments;
        final CollectionGood item = collectionGood;
        Intrinsics.checkNotNullParameter(item, "item");
        Fragment fragment = this.g;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            z = arguments.getBoolean("is_my_profile", false);
        } else {
            z = false;
        }
        if (z && getAdapterPosition() == 0) {
            UIUtils.updateLayoutMargin(this.o, -3, C1682550tmE.LIZLLL, -3, -3);
        }
        CollectionStatus productStatus = item.getProductStatus();
        if (productStatus != null) {
            purchaseStatus = productStatus.getPurchaseStatus();
        } else {
            purchaseStatus = true;
        }
        DraweeController draweeController = null;
        String strRelease = "";
        if (purchaseStatus) {
            this.p.setVisibility(8);
            this.q.setVisibility(8);
            this.i.setVisibility(0);
            this.l.setVisibility(0);
            if (TiktokSkinHelper.isNightMode()) {
                this.a.setBackgroundResource(R.drawable.__res_0x7f081185);
                this.q.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            } else {
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            }
        } else {
            this.p.setVisibility(0);
            DmtTextView dmtTextView = this.p;
            CollectionStatus productStatus2 = item.getProductStatus();
            if (productStatus2 != null) {
                purchaseReason = productStatus2.getPurchaseReason();
            } else {
                purchaseReason = null;
            }
            dmtTextView.setText(purchaseReason);
            this.q.setVisibility(0);
            DmtTextView dmtTextView2 = this.q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("商品");
            CollectionStatus productStatus3 = item.getProductStatus();
            if (productStatus3 == null || (purchaseReason2 = productStatus3.getPurchaseReason()) == null) {
                purchaseReason2 = "";
            }
            sb.append(purchaseReason2);
            dmtTextView2.setText(StringBuilderCache.release(sb));
            this.l.setVisibility(8);
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            this.i.setVisibility(8);
            if (TiktokSkinHelper.isNightMode()) {
                this.a.setBackgroundResource(R.drawable.__res_0x7f081185);
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF"));
                this.q.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            } else {
                this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            }
        }
        Integer itemType = item.getItemType();
        int i = 2;
        if (itemType != null) {
            if (itemType.intValue() == 1) {
                TextView textView = this.h;
                String title3 = item.getTitle();
                if (title3 != null) {
                    strRelease = title3;
                }
                textView.setText(strRelease);
                this.k.setVisibility(8);
                CollectionStatus productStatus4 = item.getProductStatus();
                if (productStatus4 == null || productStatus4.getPurchaseStatus()) {
                    ProductSell productSell = item.getProductSell();
                    if (productSell != null && (sellNum = productSell.getSellNum()) != null && sellNum.intValue() > 0) {
                        this.j.setVisibility(0);
                        TextView textView2 = this.j;
                        ProductSell productSell2 = item.getProductSell();
                        if (productSell2 != null) {
                            sellTxt = productSell2.getSellTxt();
                        } else {
                            sellTxt = null;
                        }
                        textView2.setText(sellTxt);
                        UIUtils.updateLayoutMargin(this.j, C1682550tmE.LIZIZ, -3, -3, -3);
                    } else {
                        this.j.setVisibility(8);
                    }
                }
                List<ProductSellPoints> productSellPoints = item.getProductSellPoints();
                int screenWidth = ScreenUtil.INSTANCE.getScreenWidth() - DuxUnitExtensionKt.dp2px(138);
                LinearLayout secondLineContainer = this.l;
                Intrinsics.checkNotNullExpressionValue(secondLineContainer, "secondLineContainer");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (secondLineContainer.getChildCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(secondLineContainer);
                }
                productSellPoints.isEmpty();
                int iDp2px = DuxUnitExtensionKt.dp2px(8);
                int iDp2px2 = DuxUnitExtensionKt.dp2px(12);
                int i2 = 0;
                for (ProductSellPoints productSellPoints2 : productSellPoints) {
                    TxtModel text = productSellPoints2.getText();
                    if (text != null) {
                        if (i2 > i) {
                            break;
                        }
                        if (productSellPoints2.getIcon() != null) {
                            if (screenWidth <= iDp2px + iDp2px2) {
                                break;
                            }
                            if (i2 > 0) {
                                screenWidth -= iDp2px;
                            }
                            screenWidth -= iDp2px2;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (objectRef.element == 0) {
                            ?? textPaint = new TextPaint();
                            textPaint.setTextSize(com.bytedance.dux.tools.DuxUnitExtensionKt.LJ(11));
                            objectRef.element = textPaint;
                        }
                        T t2 = objectRef.element;
                        Intrinsics.checkNotNull(t2);
                        float fMeasureText = ((Paint) t2).measureText(text.getTxt());
                        if (fMeasureText >= screenWidth) {
                            break;
                        }
                        if (z2) {
                            AnimatedImageView animatedImageView = new AnimatedImageView(secondLineContainer.getContext());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px2, iDp2px2);
                            if (i2 > 0) {
                                layoutParams.setMarginStart(iDp2px);
                            }
                            secondLineContainer.addView(animatedImageView, layoutParams);
                            UrlModel icon = productSellPoints2.getIcon();
                            if (icon != null && (urlList = icon.getUrlList()) != null && !urlList.isEmpty()) {
                                FrescoHelper.LJIIJJI(productSellPoints2.getIcon(), animatedImageView);
                            } else {
                                this.f4199m.setController(draweeController);
                            }
                        }
                        TextView textView3 = new TextView(secondLineContainer.getContext());
                        textView3.setMaxLines(1);
                        textView3.setTextSize(11.0f);
                        textView3.setEllipsize(TextUtils.TruncateAt.END);
                        textView3.setTextColor(ColorUtils.rgbaStrToArgbInt(text.getColor(), ViewCompat.MEASURED_STATE_MASK));
                        textView3.setText(text.getTxt());
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        if (i2 > 0 && productSellPoints2.getIcon() == null) {
                            layoutParams2.setMarginStart(iDp2px);
                            screenWidth -= iDp2px;
                        }
                        secondLineContainer.addView(textView3, layoutParams2);
                        screenWidth -= (int) fMeasureText;
                        i2++;
                        draweeController = null;
                        i = 2;
                    }
                }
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
                this.n.setVisibility(8);
                cover = item.getCover();
                if (cover == null) {
                    cover = new UrlModel();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1 collectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1, View view) {
                        String simpleName;
                        collectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1.getClass();
                        C20626615gj.LIZ(item.getPromotionId());
                        BstSDK.INSTANCE.clickTrack(this.h2("click_product"));
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            CollectionGood collectionGood2 = item;
                            C20627015gn c20627015gn = this;
                            C1033470ctK c1033470ctK = new C1033470ctK(ECEntryType.ON_CLICK_EVENT, "collection_goods", "click_collection_card", 24);
                            ECSdk eCSdk = ECSdk.INSTANCE;
                            ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42(collectionGood2, c20627015gn, 22);
                            eCSdk.getClass();
                            ECSdk.LIZ(currentActivity, c1033470ctK, aLambdaS567S0200000_42);
                        }
                        C20627015gn c20627015gn2 = this;
                        InterfaceC20626815gl interfaceC20626815gl = c20627015gn2.d;
                        c20627015gn2.getItemPosition();
                        interfaceC20626815gl.LIZIZ();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(collectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                if (itemType.intValue() == 2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS53S0100000_16(this, 46));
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
                        this.l.setVisibility(8);
                        this.i.setVisibility(8);
                        this.n.setVisibility(0);
                        TextView textView5 = this.n;
                        textView5.setText(textView5.getContext().getString(R.string.__res_0x7f111905));
                        this.k.setVisibility(8);
                        WillingListItemTag tagInfo2 = item.getTagInfo();
                        long jLongValue2 = 0;
                        if (tagInfo2 != null && (count2 = tagInfo2.getCount()) != null) {
                            jLongValue = count2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (((int) jLongValue) > 0) {
                            this.j.setVisibility(0);
                            TextView textView6 = this.j;
                            Context context2 = textView6.getContext();
                            Object[] objArr = new Object[1];
                            WillingListItemTag tagInfo3 = item.getTagInfo();
                            if (tagInfo3 != null && (count = tagInfo3.getCount()) != null) {
                                jLongValue2 = count.longValue();
                            }
                            String displayCount = IESUIUtils.getDisplayCount(jLongValue2, "w");
                            Intrinsics.checkNotNullExpressionValue(displayCount, "getDisplayCount(...)");
                            objArr[0] = displayCount;
                            textView6.setText(context2.getString(R.string.__res_0x7f1115d7, objArr));
                            UIUtils.updateLayoutMargin(this.j, 0, -3, -3, -3);
                        } else {
                            this.j.setVisibility(8);
                        }
                        WillingListItemTag tagInfo4 = item.getTagInfo();
                        if (tagInfo4 == null || (cover = tagInfo4.getCover()) == null) {
                            cover = new UrlModel();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS54S0200000_42(item, this, 28));
                    }
                } else {
                    this.n.setVisibility(0);
                    CollectionGrouponInfo grouponInfo = item.getGrouponInfo();
                    if (grouponInfo != null) {
                        cover = grouponInfo.getCover();
                    } else {
                        cover = null;
                    }
                    TextView textView7 = this.h;
                    CollectionGrouponInfo grouponInfo2 = item.getGrouponInfo();
                    if (grouponInfo2 != null) {
                        title = grouponInfo2.getTitle();
                    } else {
                        title = null;
                    }
                    textView7.setText(title);
                    TextView textView8 = this.n;
                    textView8.setText(textView8.getContext().getString(R.string.__res_0x7f1117d7));
                    LinearLayout secondLineContainer2 = this.l;
                    Intrinsics.checkNotNullExpressionValue(secondLineContainer2, "secondLineContainer");
                    CollectionGrouponInfo grouponInfo3 = item.getGrouponInfo();
                    if (grouponInfo3 != null) {
                        favoriteTag = grouponInfo3.getFavoriteTag();
                    } else {
                        favoriteTag = null;
                    }
                    if (secondLineContainer2.getChildCount() > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(secondLineContainer2);
                    }
                    if (!TextUtils.isEmpty(favoriteTag)) {
                        TextView textView9 = new TextView(secondLineContainer2.getContext());
                        textView9.setMaxLines(1);
                        textView9.setTextSize(11.0f);
                        textView9.setEllipsize(TextUtils.TruncateAt.END);
                        textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(secondLineContainer2.getContext().getResources(), R.color.__res_0x7f061720));
                        textView9.setText(favoriteTag);
                        secondLineContainer2.addView(textView9, new LinearLayout.LayoutParams(-2, -2));
                    }
                    this.j.setVisibility(8);
                    CollectionStatus productStatus5 = item.getProductStatus();
                    if (productStatus5 == null || productStatus5.getPurchaseStatus()) {
                        this.k.setVisibility(0);
                        TextView textView10 = this.k;
                        textView10.setPaintFlags(textView10.getPaintFlags() | 16);
                        TextView textView11 = this.k;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((char) 165);
                        Context context3 = this.k.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        CollectionGrouponInfo grouponInfo4 = item.getGrouponInfo();
                        if (grouponInfo4 != null && (originAmount = grouponInfo4.getOriginAmount()) != null && (iIntValue = originAmount.intValue()) != 0) {
                            String string = context3.getString(R.string.__res_0x7f1117d1, Float.valueOf(iIntValue / 100.0f));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            try {
                                String[] strArr = (String[]) new Regex("[.]").split(string, 0).toArray(new String[0]);
                                if (TextUtils.equals(strArr[1], "00")) {
                                    strRelease = strArr[0];
                                } else if (StringsKt__StringsJVMKt.endsWith$default(strArr[1], "0", false, 2, null)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strArr[0]);
                                    sb3.append('.');
                                    sb3.append((Object) strArr[1].subSequence(0, 2));
                                    strRelease = StringBuilderCache.release(sb3);
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strArr[0]);
                                    sb4.append('.');
                                    sb4.append(strArr[1]);
                                    strRelease = StringBuilderCache.release(sb4);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.col26", "gegroripri1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        sb2.append(strRelease);
                        textView11.setText(StringBuilderCache.release(sb2));
                    }
                    PriceTextView priceTextView2 = this.i;
                    CollectionGrouponInfo grouponInfo5 = item.getGrouponInfo();
                    if (grouponInfo5 != null && (actualAmount = grouponInfo5.getActualAmount()) != null) {
                        iIntValue2 = actualAmount.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    Context context4 = this.i.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    priceTextView2.LIZ(iIntValue2, C1392005Qd.LIZ(context4, R.color.__res_0x7f060156));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS54S0200000_42(item, this, 27));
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
            List<String> urlList2 = cover.getUrlList();
            if (urlList2 != null && !urlList2.isEmpty()) {
                FrescoHelper.LJIIJJI(cover, this.f4199m);
            } else {
                this.f4199m.setController(null);
            }
        }
        C1271880j5r.LIZIZ().LJI(item.getAuthorId(), item.getSecAuthorId());
        Fragment fragment2 = this.g;
        if ((fragment2 instanceof GoodsCollectFragment) && (goodsCollectFragment = (GoodsCollectFragment) fragment2) != null) {
            goodsCollectFragment.OV(getAdapterPosition(), false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.a, new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6 collectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",3,");
                        sb5.append(collectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6.toString());
                        sb5.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.col1.CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6", "com_ss_android_ugc_aweme_commerce_sdk_collection_CollectionGoodListAdapter$CollectionGoodViewHolderV2$onBind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C20627015gn c20627015gn = this;
                boolean z3 = false;
                z3 = false;
                int iIntValue4 = 0;
                if (c20627015gn.c != null && (TextUtils.isEmpty(c20627015gn.f) || Intrinsics.areEqual(this.f, AccountService.LIZLLL().userService().getCurUserId()))) {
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
                    C20627015gn c20627015gn2 = this;
                    C20627515gs c20627515gs = new C20627515gs(numValueOf, itemId, itemStatus, boolValueOf, promotionId, authorId, secAuthorId, 2, metaParam, productId, c20627015gn2.b);
                    ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(c20627015gn2, 172);
                    c20627315gq.getClass();
                    C20627315gq.LIZ(fragmentManager, c20627515gs, aLambdaS926S0100000_42);
                    z3 = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                if (boolValueOf2 != null) {
                    return boolValueOf2.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final String j2(View view, BcmParams bcmParams) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strI2 = i2();
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        if (bcmParams == null) {
            bcmParams = new BcmParams();
        }
        bcmParams.put("bst_group_type", "product");
        return btmSDK.createJumpSourceBtmToken(strI2, pageFinderVia, bcmParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20627015gn(View view, String str, FragmentManager fragmentManager, InterfaceC20626815gl listener, Set<CollectionGood> emittedProductIds, String str2, Fragment fragment) {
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
        this.i = (PriceTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d58);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wrw);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ol);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xki);
        this.f4199m = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7e);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7v);
        this.o = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5af_res_0x7f0acb0c);
        this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6m);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6p);
    }
}
