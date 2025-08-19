package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769880U1v extends PagerAdapter implements ViewPager.OnPageChangeListener {
    public final Context a;
    public final ViewPager b;
    public final List<? extends GrootDetailInfoStruct> c;
    public int d;
    public InterfaceC756880Tfn e;
    public boolean f;
    public final UrlModel g;
    public final UrlModel h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return view == obj;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() throws Resources.NotFoundException {
        super.notifyDataSetChanged();
        if (!this.f) {
            this.b.setAdapter(this);
            this.b.setClipChildren(false);
            this.b.setOffscreenPageLimit(2);
            this.b.setPageTransformer(true, new ViewPager.PageTransformer() { // from class: X.0U21
                @Override // androidx.viewpager.widget.ViewPager.PageTransformer
                public final void transformPage(View page, float f) {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    Intrinsics.checkNotNullParameter(page, "page");
                    float fAbs = Math.abs(f);
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(page, R.id.ao2);
                    RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(C04AB.LIZ(page.getContext(), 5.0f));
                    Intrinsics.checkNotNullExpressionValue(roundingParamsFromCornersRadius, "fromCornersRadius(...)");
                    roundingParamsFromCornersRadius.setPadding(C04AB.LIZ(page.getContext(), 3.5f));
                    if (fAbs < 0.5d) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                    }
                    roundingParamsFromCornersRadius.setBorder(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, C04AB.LIZ(page.getContext(), 2.0f));
                    ((GenericDraweeHierarchy) draweeView.getHierarchy()).setRoundingParams(roundingParamsFromCornersRadius);
                    if (f <= 1.0f) {
                        float fAbs2 = 1.0f - (Math.abs(f) * 0.100000024f);
                        page.setScaleX(fAbs2);
                        page.setScaleY(fAbs2);
                        if (f > 0.0f) {
                            page.setTranslationX((-fAbs2) * 2);
                            return;
                        } else {
                            if (f >= 0.0f) {
                                return;
                            }
                            page.setTranslationX(fAbs2 * 2);
                            return;
                        }
                    }
                    page.setScaleX(0.9f);
                    page.setScaleY(0.9f);
                }
            });
            this.b.addOnPageChangeListener(this);
            this.f = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.d = i;
        InterfaceC756880Tfn interfaceC756880Tfn = this.e;
        if (interfaceC756880Tfn != null) {
            String speciesName = this.c.get(i).getSpeciesName();
            if (speciesName == null) {
                speciesName = "";
            }
            interfaceC756880Tfn.LIZ(speciesName);
        }
    }

    public C769880U1v(Context mContext, ViewPager mViewPager) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mViewPager, "mViewPager");
        this.a = mContext;
        this.b = mViewPager;
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.g = new UrlModel();
        UrlModel urlModel = new UrlModel();
        this.h = urlModel;
        C01KX c01kxLIZ = C010L.LIZ();
        if (c01kxLIZ != null) {
            listLIZ = c01kxLIZ.LIZ();
        } else {
            listLIZ = null;
        }
        urlModel.setUrlList(listLIZ);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Resources.NotFoundException {
        boolean z;
        List<String> listLIZIZ;
        List<String> urlList;
        String string;
        Resources resources;
        String string2;
        Resources resources2;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d14f1, (ViewGroup) null);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ao2);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c8d);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.esq);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq__res_0x7f0a883c);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yry);
        textView4.setText(this.c.get(i).getSpeciesName());
        if (this.c.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            Context context = this.a;
            if (context != null && (resources2 = context.getResources()) != null) {
                string2 = resources2.getString(R.string.__res_0x7f1137e7);
            } else {
                string2 = null;
            }
            textView4.setText(string2);
            try {
                Object extra = this.c.get(i).getExtra();
                Intrinsics.checkNotNull(extra, "null cannot be cast to non-null type kotlin.String");
                SpannableString spannableString = new SpannableString((String) extra);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-1), 2, 8, 33);
                textView3.setText(spannableString);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.w.ban.vie23", "ins8it", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(this.h));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.callerId("VEVideoPublishEditActivity");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            container.addView(viewInflate);
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        if (i == this.c.size() - 1) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            Context context2 = this.a;
            if (context2 != null && (resources = context2.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f1137d5);
            } else {
                string = null;
            }
            textView4.setText(string);
            try {
                Object extra2 = this.c.get(i).getExtra();
                Intrinsics.checkNotNull(extra2, "null cannot be cast to non-null type kotlin.String");
                SpannableString spannableString2 = new SpannableString((String) extra2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(-1), 2, 8, 33);
                textView3.setText(spannableString2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.w.ban.vie23", "ins8it", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(this.h));
            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad2.callerId("VEVideoPublishEditActivity");
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
        } else {
            if (!TextUtils.isEmpty(this.c.get(i).getCategoryName())) {
                textView.setText(this.c.get(i).getCategoryName());
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if (!TextUtils.isEmpty(this.c.get(i).getCommonName())) {
                textView2.setText(this.c.get(i).getCommonName());
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            String string3 = this.a.getResources().getString(R.string.__res_0x7f1137e4);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            float prob = this.c.get(i).getProb();
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format("%s", Arrays.copyOf(new Object[]{Integer.valueOf((int) (prob * 100))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append('%');
            String str2 = String.format(string3, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView3.setText(str2);
            this.g.setUrlList(new ArrayList());
            C01KX c01kxLIZ = C010L.LIZ();
            if (c01kxLIZ != null && (listLIZIZ = c01kxLIZ.LIZIZ()) != null && (urlList = this.g.getUrlList()) != null) {
                urlList.addAll(listLIZIZ);
            }
            List<String> urlList2 = this.g.getUrlList();
            if (urlList2 != null) {
                urlList2.add(0, this.c.get(i).getBaikeHeadImage());
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(this.g));
            lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad3.callerId("VEVideoPublishEditActivity");
            lightenImageRequestBuilderLoad3.into(smartImageView);
            lightenImageRequestBuilderLoad3.display();
        }
        viewInflate.setContentDescription(textView4.getText());
        container.addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
    }
}
