package X;

import Y.ACListenerS20S0200000_7;
import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.business.IFindSameGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsData;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4FindSameItemView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Ccd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321760Ccd extends ConstraintLayout {
    public final C0CWP a;
    public final InterfaceC321340Cbx b;
    public final SimpleDraweeView c;
    public final TextView d;
    public final ImageView e;
    public final ImageView f;
    public final ConstraintLayout g;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FindSameView", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FindSameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(C320660Car c320660Car) {
        InterfaceC321780Ccf interfaceC321780Ccf;
        List<SameGoodsItem> feed;
        InterfaceC321780Ccf interfaceC321780Ccf2;
        List<PicSearchGoodsData> businessData;
        int size;
        boolean z;
        boolean z2;
        ECUrlModel remote;
        ECUrlModel remote2;
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
        CommonFindSameElement commonFindSameElement;
        CommonFindSameElement commonFindSameElement2;
        ImageModel defaultImage;
        CommonFindSameElement commonFindSameElement3;
        ImageModel defaultImage2;
        List<View> children;
        List<View> listSubList;
        InterfaceC321780Ccf interfaceC321780Ccf3;
        Integer statusCodeInt;
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL2;
        List<PicSearchGoodsData> listSubList2;
        View childAt;
        AnchorV4FindSameItemView anchorV4FindSameItemView;
        Integer type;
        List<SameGoodsItem> listSubList3;
        View childAt2;
        AnchorV4FindSameItemView anchorV4FindSameItemView2;
        Integer type2;
        PicSearchGoodsResponseWrapperDTO picSearchGoodsResponseWrapperDTO;
        IFindSameGoodsResponseWrapperDTO iFindSameGoodsResponseWrapperDTO;
        Integer type3 = null;
        if (c320660Car != null) {
            interfaceC321780Ccf = c320660Car.LJIJ;
        } else {
            interfaceC321780Ccf = null;
        }
        if ((interfaceC321780Ccf instanceof IFindSameGoodsResponseWrapperDTO) && (iFindSameGoodsResponseWrapperDTO = (IFindSameGoodsResponseWrapperDTO) interfaceC321780Ccf) != null) {
            feed = iFindSameGoodsResponseWrapperDTO.getFeed();
        } else {
            feed = null;
        }
        if (c320660Car != null) {
            interfaceC321780Ccf2 = c320660Car.LJIJ;
        } else {
            interfaceC321780Ccf2 = null;
        }
        if ((interfaceC321780Ccf2 instanceof PicSearchGoodsResponseWrapperDTO) && (picSearchGoodsResponseWrapperDTO = (PicSearchGoodsResponseWrapperDTO) interfaceC321780Ccf2) != null) {
            businessData = picSearchGoodsResponseWrapperDTO.getBusinessData();
        } else {
            businessData = null;
        }
        if (feed != null) {
            size = feed.size();
        } else {
            size = 0;
        }
        if (size >= 3) {
            z = true;
        } else {
            z = false;
        }
        if (businessData != null && businessData.size() >= 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c320660Car != null && (interfaceC321780Ccf3 = c320660Car.LJIJ) != null && (statusCodeInt = interfaceC321780Ccf3.getStatusCodeInt()) != null && statusCodeInt.intValue() == 0 && (z || z2)) {
            if (feed != null && feed.size() >= 3 && (listSubList3 = feed.subList(0, 3)) != null) {
                int i = 0;
                for (Object obj : listSubList3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SameGoodsItem sameGoodsItem = (SameGoodsItem) obj;
                    ConstraintLayout constraintLayout = this.g;
                    if (constraintLayout != null) {
                        childAt2 = constraintLayout.getChildAt(i);
                    } else {
                        childAt2 = null;
                    }
                    if ((childAt2 instanceof AnchorV4FindSameItemView) && (anchorV4FindSameItemView2 = (AnchorV4FindSameItemView) childAt2) != null) {
                        InterfaceC321340Cbx interfaceC321340Cbx = this.b;
                        CommonFindSameElement commonFindSameElement4 = c320660Car.LJIIZILJ;
                        if (commonFindSameElement4 != null) {
                            type2 = commonFindSameElement4.getType();
                        } else {
                            type2 = null;
                        }
                        AnchorV4FindSameItemView.D1(anchorV4FindSameItemView2, i, interfaceC321340Cbx, sameGoodsItem, null, type2, 8);
                    }
                    i = i2;
                }
            }
            if (businessData != null && businessData.size() >= 3 && (listSubList2 = businessData.subList(0, 3)) != null) {
                int i3 = 0;
                for (Object obj2 : listSubList2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PicSearchGoodsData picSearchGoodsData = (PicSearchGoodsData) obj2;
                    ConstraintLayout constraintLayout2 = this.g;
                    if (constraintLayout2 != null) {
                        childAt = constraintLayout2.getChildAt(i3);
                    } else {
                        childAt = null;
                    }
                    if ((childAt instanceof AnchorV4FindSameItemView) && (anchorV4FindSameItemView = (AnchorV4FindSameItemView) childAt) != null) {
                        InterfaceC321340Cbx interfaceC321340Cbx2 = this.b;
                        CommonFindSameElement commonFindSameElement5 = c320660Car.LJIIZILJ;
                        if (commonFindSameElement5 != null) {
                            type = commonFindSameElement5.getType();
                        } else {
                            type = null;
                        }
                        AnchorV4FindSameItemView.D1(anchorV4FindSameItemView, i3, interfaceC321340Cbx2, null, picSearchGoodsData, type, 4);
                    }
                    i3 = i4;
                }
            }
            InterfaceC321340Cbx interfaceC321340Cbx3 = this.b;
            if (interfaceC321340Cbx3 != null && (interfaceC321930CcuLJIILJJIL2 = interfaceC321340Cbx3.LJIILJJIL()) != null) {
                CommonFindSameElement commonFindSameElement6 = c320660Car.LJIIZILJ;
                if (commonFindSameElement6 != null) {
                    type3 = commonFindSameElement6.getType();
                }
                interfaceC321930CcuLJIILJJIL2.LJJIL(3, 0, type3);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS20S0200000_7(c320660Car, this, 9));
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout3 = this.g;
        if (constraintLayout3 != null && (children = ViewKt.getChildren(constraintLayout3)) != null && children.size() > 3 && children != null && (listSubList = children.subList(0, 4)) != null) {
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
        }
        SimpleDraweeView simpleDraweeView = this.c;
        if (c320660Car != null && (commonFindSameElement3 = c320660Car.LJIIZILJ) != null && (defaultImage2 = commonFindSameElement3.getDefaultImage()) != null) {
            remote = defaultImage2.getRemote();
        } else {
            remote = null;
        }
        ECFrescoHelper.bindImage(simpleDraweeView, remote);
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS8S0300000_7(this, c320660Car, textView, 9));
        }
        SimpleDraweeView simpleDraweeView2 = this.c;
        if (simpleDraweeView2 != null) {
            simpleDraweeView2.setVisibility(0);
        }
        if (c320660Car != null && (commonFindSameElement2 = c320660Car.LJIIZILJ) != null && (defaultImage = commonFindSameElement2.getDefaultImage()) != null) {
            remote2 = defaultImage.getRemote();
        } else {
            remote2 = null;
        }
        ECFrescoHelper.loadBitmapSynchronized(remote2, -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.0Ce5
            @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
            public final void accept(Object obj3) {
                final Bitmap bitmap = (Bitmap) obj3;
                final C321760Ccd c321760Ccd = this.LIZ;
                TimonTransmit.android_view_View_post(c321760Ccd, new Runnable() { // from class: X.1Eji
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float f;
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            C321760Ccd c321760Ccd2 = c321760Ccd;
                            Resources resources = c321760Ccd2.getContext().getResources();
                            int iLIZIZ = C357840Dtj.LIZIZ(24);
                            Bitmap bitmapCopy = bitmap2.copy(bitmap2.getConfig(), true);
                            Context context = c321760Ccd2.getContext();
                            int iLIZIZ2 = C357840Dtj.LIZIZ(Integer.valueOf(iLIZIZ));
                            try {
                                RenderScript renderScriptCreate = RenderScript.create(context);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2);
                                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                                Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                                while (true) {
                                    if (iLIZIZ2 <= 0) {
                                        break;
                                    }
                                    int i5 = iLIZIZ2 - 10;
                                    if (i5 > 0) {
                                        f = 10.0f;
                                    } else {
                                        f = iLIZIZ2;
                                    }
                                    scriptIntrinsicBlurCreate.setRadius(f);
                                    scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                    scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                                    if (i5 > 0) {
                                        allocationCreateFromBitmap.copyFrom(allocationCreateTyped);
                                        iLIZIZ2 = i5;
                                    } else {
                                        allocationCreateTyped.copyTo(bitmapCopy);
                                        break;
                                    }
                                }
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.BlurImage", "safelyFastBlur", "java/lang/Exception", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                            }
                            bitmap2.recycle();
                            Intrinsics.checkNotNull(bitmapCopy);
                            c321760Ccd2.setBackground(new BitmapDrawable(resources, bitmapCopy));
                        }
                    }
                });
            }
        });
        InterfaceC321340Cbx interfaceC321340Cbx4 = this.b;
        if (interfaceC321340Cbx4 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx4.LJIILJJIL()) != null) {
            if (c320660Car != null && (commonFindSameElement = c320660Car.LJIIZILJ) != null) {
                type3 = commonFindSameElement.getType();
            }
            interfaceC321930CcuLJIILJJIL.LJJIL(3, 1, type3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321760Ccd(Context context, C0CWP c0cwp, InterfaceC321340Cbx interfaceC321340Cbx) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c0cwp;
        this.b = interfaceC321340Cbx;
        View view = ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cce, this, true);
        C335180CyH.LIZ.getClass();
        if (C335180CyH.LIZIZ()) {
            setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.white));
        } else {
            setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f061920));
        }
        this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ip9);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ip__res_0x7f0a3c12);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iqd);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ip8);
        this.g = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.as0);
    }
}
