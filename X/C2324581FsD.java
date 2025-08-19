package X;

import Y.ACListenerS11S0400000_16;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.widget.ECAgreeGuide;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324581FsD extends AbstractC2324271Fri<C2324591FsE> implements InterfaceC1830370xce {
    public final LinearLayout c;
    public final TextView d;
    public final LinearLayout e;
    public final ECAgreeGuide f;
    public final /* synthetic */ C2324601FsF g;

    @Override // X.AbstractC2324271Fri
    public final View i2() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1830370xce
    public final int LLZ() {
        C2324591FsE c2324591FsE = (C2324591FsE) this.b;
        if (c2324591FsE != null) {
            return c2324591FsE.LJIILIIL;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2294591Ekw
    public final void LLJILJIL() {
        C2324591FsE c2324591FsE = (C2324591FsE) this.b;
        if (c2324591FsE == null || this.g.LIZJ.contains(Integer.valueOf(c2324591FsE.hashCode()))) {
            return;
        }
        this.g.LIZJ.add(Integer.valueOf(c2324591FsE.hashCode()));
        EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
        C2324601FsF c2324601FsF = this.g;
        ecomModuleViewEvent.LJ = c2324591FsE.LJIIIIZZ;
        ecomModuleViewEvent.LIZLLL = c2324591FsE.LJIIL;
        ShoppingGuideViewModel shoppingGuideViewModel = c2324601FsF.LIZ;
        this.itemView.getContext();
        ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
        List<C1919580zwX> list = c2324591FsE.LJII;
        if (list != null) {
            C2324601FsF c2324601FsF2 = this.g;
            for (C1919580zwX c1919580zwX : list) {
                EcomModuleViewEvent ecomModuleViewEvent2 = new EcomModuleViewEvent();
                ecomModuleViewEvent2.LJ = c2324591FsE.LJIIIIZZ;
                ecomModuleViewEvent2.LJII = c1919580zwX.LIZIZ;
                ecomModuleViewEvent2.LJIIIIZZ = c1919580zwX.LIZ;
                ecomModuleViewEvent2.LIZLLL = c2324591FsE.LJIIL;
                ShoppingGuideViewModel shoppingGuideViewModel2 = c2324601FsF2.LIZ;
                this.itemView.getContext();
                ecomModuleViewEvent2.LIZJ(shoppingGuideViewModel2, null, null);
            }
        }
        C2324771FsW c2324771FsW = new C2324771FsW(false);
        c2324771FsW.LIZLLL = c2324591FsE.LJIIL;
        ShoppingGuideViewModel shoppingGuideViewModel3 = this.g.LIZ;
        this.itemView.getContext();
        c2324771FsW.LIZJ(shoppingGuideViewModel3, null, null);
    }

    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void onBind(Object obj) {
        C08K0 c08k0;
        int iLIZ;
        String str;
        C2324591FsE data = (C2324591FsE) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        if (data.LJIIJ) {
            this.f.setVisibility(0);
            this.f.setClickCallback(new ALambdaS323S0300000_50(data, this.g, this, 6));
        } else {
            this.f.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        List<C2324761FsV> list = data.LJIIIZ;
        if (list != null) {
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2324761FsV c2324761FsV = (C2324761FsV) obj2;
                SpannableStringBuilder spannableStringBuilder = c2324761FsV.LIZ;
                if (spannableStringBuilder != null) {
                    TextView textView = new TextView(this.e.getContext());
                    textView.setText(spannableStringBuilder);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f060880));
                    textView.setIncludeFontPadding(false);
                    textView.setTextSize(2, 15.0f);
                    this.e.addView(textView);
                }
                C1920110zxO c1920110zxO = c2324761FsV.LIZIZ;
                if (c1920110zxO != null && (str = c1920110zxO.LIZ) != null) {
                    ECSmartImageView eCSmartImageView = new ECSmartImageView(this.e.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCSmartImageView, new LinearLayout.LayoutParams(-1, -2));
                    eCSmartImageView.setAdjustMode(2);
                    this.e.addView(eCSmartImageView);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(str)));
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad.into(eCSmartImageView);
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0cW4
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            ECSmartImageView eCSmartImageView2;
                            if ((view instanceof ECSmartImageView) && (eCSmartImageView2 = (ECSmartImageView) view) != null && imageInfo != null) {
                                eCSmartImageView2.setImageInfo(imageInfo);
                                eCSmartImageView2.requestLayout();
                            }
                        }
                    });
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, r1.getChildCount() - 1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    if (i > 0) {
                        iLIZ = C047S.LIZ(8);
                    } else {
                        iLIZ = 0;
                    }
                    C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iLIZ);
                }
                i = i2;
            }
        }
        if (this.e.getChildCount() > 0) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        C2322421Foj.LIZLLL(this.d, this.g.LIZ, data.LJI);
        List<C1919580zwX> list2 = data.LJII;
        if (list2 != null && (!list2.isEmpty())) {
            C2324601FsF c2324601FsF = this.g;
            this.c.setVisibility(0);
            int size = list2.size() - this.c.getChildCount();
            if (size > 0) {
                int i3 = 0;
                do {
                    Context context = this.c.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C08K0 c08k02 = new C08K0(context);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    if (this.c.getChildCount() > 0) {
                        layoutParams.setMargins(0, C047S.LIZ(8), 0, 0);
                    }
                    this.c.addView(c08k02, layoutParams);
                    i3++;
                } while (i3 < size);
            }
            int childCount = this.c.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1919580zwX c1919580zwX = (C1919580zwX) CollectionsKt___CollectionsKt.getOrNull(list2, i4);
                if (c1919580zwX == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i4);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setVisibility(8);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i4);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.setVisibility(0);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof C08K0) && (c08k0 = (C08K0) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3) != null) {
                            c08k0.setSugText(c1919580zwX.LIZ);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, new ACListenerS11S0400000_16(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, c2324601FsF, c1919580zwX, data, 0));
                    }
                }
            }
            return;
        }
        this.c.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324581FsD(C2324601FsF c2324601FsF, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = c2324601FsF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lzn);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pta);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_0_res_0x7f0a65e6);
        this.f = (ECAgreeGuide) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._9a_res_0x7f0a05d9);
    }
}
