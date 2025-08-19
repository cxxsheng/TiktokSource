package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.view;

import X.AnonymousClass0701;
import X.C06SV;
import X.C07SV;
import X.C07TB;
import X.C07TC;
import X.C0XNL;
import X.C10948049v;
import X.C1621630sBy;
import X.C1669806Yz;
import X.C1908007Sp;
import X.C2225208gx;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils.ReplayDanmakuUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSGifDanmuTextView extends LinearLayout {
    public CharSequence a;
    public CharSequence b;
    public C07SV c;
    public List<String> d;
    public int e;
    public float f;
    public int g;
    public C07TB h;
    public final List<View> i;
    public final Map<View, Drawable> j;
    public final Map<View, IImageModel> k;

    public final Map<View, Drawable> getDanmuImageDrawable() {
        return this.j;
    }

    public final Map<View, IImageModel> getDanmuImageModel() {
        return this.k;
    }

    public final List<View> getDanmuSections() {
        return this.i;
    }

    public final void LIZ() {
        float fLIZ;
        int height;
        float f;
        IImageModel iImageModel;
        float width;
        int height2;
        C1908007Sp c1908007Sp;
        for (View view : this.i) {
            if (view instanceof C10948049v) {
                LIZIZ((C10948049v) view);
            } else if (view instanceof HSImageView) {
                C07SV c07sv = this.c;
                if (c07sv != null && (c1908007Sp = c07sv.LIZ) != null) {
                    fLIZ = c1908007Sp.LIZLLL;
                } else {
                    fLIZ = C06SV.LIZ(getContext(), 24.0f);
                }
                IImageModel iImageModel2 = (IImageModel) ((LinkedHashMap) this.k).get(view);
                if (iImageModel2 != null) {
                    height = iImageModel2.getHeight();
                } else {
                    height = 0;
                }
                if (height > 0 && (iImageModel = (IImageModel) ((LinkedHashMap) this.k).get(view)) != null && iImageModel.getWidth() > 0) {
                    IImageModel iImageModel3 = (IImageModel) ((LinkedHashMap) this.k).get(view);
                    if (iImageModel3 != null) {
                        width = iImageModel3.getWidth();
                    } else {
                        width = 1.0f;
                    }
                    IImageModel iImageModel4 = (IImageModel) ((LinkedHashMap) this.k).get(view);
                    if (iImageModel4 != null) {
                        height2 = iImageModel4.getHeight();
                    } else {
                        height2 = 1;
                    }
                    f = width / height2;
                } else {
                    f = 2.1333334f;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.height = (int) fLIZ;
                layoutParams.width = (int) (f * fLIZ);
                C1669806Yz.LIZ(this, 16);
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) C06SV.LIZ(view.getContext(), 1.0f);
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) C06SV.LIZ(view.getContext(), 1.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    public final void setTextSize(float f) {
        LIZ();
    }

    public final void setShadowLayer(C07TB c07tb) {
        this.h = c07tb;
        if (c07tb != null) {
            LIZ();
        }
    }

    public final void setGradientColors(List<String> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.d = colors;
        LIZ();
    }

    public final void setTextSingleColor(int i) {
        this.e = i;
        this.d = null;
        LIZ();
    }

    public final C10948049v LIZJ(CharSequence charSequence) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C10948049v c10948049v = new C10948049v(context, null, 0);
        c10948049v.setText(charSequence);
        LIZIZ(c10948049v);
        return c10948049v;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.bar.v.vsg3", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_barrage_view_VSGifDanmuTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C10948049v c10948049v) {
        int iLIZJ;
        C1908007Sp c1908007Sp;
        int size;
        String str;
        String str2;
        String str3;
        String str4;
        if (c10948049v != null) {
            c10948049v.setMaxLines(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10948049v, layoutParams);
            if (!CollectionUtils.isEmpty(this.d)) {
                List<String> list = this.d;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                String str5 = "ffffff";
                if (size > 1) {
                    List<String> list2 = this.d;
                    if (list2 == null || (str3 = list2.get(0)) == null) {
                        str3 = "ffffff";
                    }
                    int iLIZJ2 = ReplayDanmakuUtilsKt.LIZJ(str3);
                    List<String> list3 = this.d;
                    if (list3 != null && (str4 = list3.get(list3.size() - 1)) != null) {
                        str5 = str4;
                    }
                    c10948049v.LJIJJLI(iLIZJ2, ReplayDanmakuUtilsKt.LIZJ(str5));
                } else {
                    List<String> list4 = this.d;
                    if (list4 != null && list4.size() == 1) {
                        List<String> list5 = this.d;
                        if (list5 == null || (str = list5.get(0)) == null) {
                            str = "ffffff";
                        }
                        int iLIZJ3 = ReplayDanmakuUtilsKt.LIZJ(str);
                        List<String> list6 = this.d;
                        if (list6 != null && (str2 = list6.get(0)) != null) {
                            str5 = str2;
                        }
                        c10948049v.LJIJJLI(iLIZJ3, ReplayDanmakuUtilsKt.LIZJ(str5));
                    }
                }
            } else {
                c10948049v.setTextColor(this.e);
            }
            c10948049v.LJIJJ(this.f, this.g);
            C07TB c07tb = this.h;
            if (c07tb != null) {
                c10948049v.setShadowLayer(c07tb.LIZ, c07tb.LIZIZ, c07tb.LIZJ, c07tb.LIZLLL);
            }
            C07SV c07sv = this.c;
            if (c07sv != null && (c1908007Sp = c07sv.LIZ) != null) {
                iLIZJ = c1908007Sp.LIZJ;
            } else {
                iLIZJ = C1621630sBy.LIZJ(28.0f);
            }
            c10948049v.setTextSize(0, iLIZJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSGifDanmuTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = "";
        this.e = ReplayDanmakuUtilsKt.LIZJ("FFFFFF");
        C06SV.LIZ(getContext(), 24.0f);
        C06SV.LIZ(getContext(), 18.0f);
        this.f = C1621630sBy.LIZIZ(0.5f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000");
        C1621630sBy.LIZIZ(16.0f);
        this.i = new ArrayList();
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bf9, R.attr.__res_0x7f040bfa, R.attr.__res_0x7f040bfb});
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.getDimension(2, C1621630sBy.LIZJ(16.0f));
            this.e = typedArrayObtainStyledAttributes.getColor(1, ReplayDanmakuUtilsKt.LIZJ("FFFFFF"));
            String string = typedArrayObtainStyledAttributes.getString(0);
            Intrinsics.checkNotNull(string, "null cannot be cast to non-null type kotlin.CharSequence");
            this.a = string;
            this.b = string;
            if (!TextUtils.isEmpty(string)) {
                LIZLLL(null, "", this.a);
            }
        }
    }

    public final void LIZLLL(C07SV c07sv, String episodeId, CharSequence charSequence) {
        Matcher matcher;
        float f;
        C1908007Sp c1908007Sp;
        C1908007Sp c1908007Sp2;
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((ArrayList) this.i).clear();
        if (charSequence != null) {
            this.c = c07sv;
            this.a = charSequence;
            this.b = charSequence;
            SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
            try {
                matcher = C07TC.LIZ.matcher(this.b);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.bar.v.vsg3", "prsma1emuntgifem", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (matcher == null) {
                Intrinsics.checkNotNull(spannableStringValueOf);
                ((ArrayList) this.i).add(LIZJ(spannableStringValueOf));
            } else {
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    Drawable realDrawable = AnonymousClass0701.LJ().getRealDrawable(strGroup);
                    if (realDrawable == null) {
                        if (iEnd >= spannableStringValueOf.length() - 1) {
                            Intrinsics.checkNotNull(spannableStringValueOf);
                            ((ArrayList) this.i).add(LIZJ(spannableStringValueOf));
                            break;
                        }
                    } else {
                        getContext();
                        C07SV c07sv2 = this.c;
                        float f2 = 50.0f;
                        if (c07sv2 != null && (c1908007Sp2 = c07sv2.LIZ) != null) {
                            f = c1908007Sp2.LIZIZ;
                        } else {
                            f = 50.0f;
                        }
                        Pattern pattern = C07TC.LIZ;
                        float intrinsicWidth = realDrawable.getIntrinsicWidth() / (realDrawable.getIntrinsicHeight() + 0.0f);
                        if (realDrawable.getIntrinsicWidth() == -1) {
                            intrinsicWidth = 2.1333334f;
                        }
                        int i = (int) ((intrinsicWidth * f) + 0.5f);
                        getContext();
                        C07SV c07sv3 = this.c;
                        if (c07sv3 != null && (c1908007Sp = c07sv3.LIZ) != null) {
                            f2 = c1908007Sp.LIZIZ;
                        }
                        int i2 = (int) (f2 + 0.5f);
                        String string = this.b.subSequence(iStart, iEnd).toString();
                        if (spannableStringValueOf != null && spannableStringValueOf.length() != 0 && iStart >= 0 && iStart <= spannableStringValueOf.length() && iStart <= iEnd && iEnd <= spannableStringValueOf.length()) {
                            realDrawable.setBounds(0, 0, i, i2);
                            C2225208gx c2225208gx = new C2225208gx(realDrawable);
                            c2225208gx.a = 6;
                            c2225208gx.b = 6;
                            c2225208gx.c = string;
                            spannableStringValueOf.setSpan(c2225208gx, iStart, iEnd, 33);
                        }
                        if (iEnd == spannableStringValueOf.length() - 1) {
                            Intrinsics.checkNotNull(spannableStringValueOf);
                            ((ArrayList) this.i).add(LIZJ(spannableStringValueOf));
                        }
                    }
                }
                Intrinsics.checkNotNull(spannableStringValueOf);
                ((ArrayList) this.i).add(LIZJ(spannableStringValueOf));
            }
            Iterator<View> it = this.i.iterator();
            while (it.hasNext()) {
                addView(it.next());
            }
        }
    }
}
