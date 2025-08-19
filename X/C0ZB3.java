package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.mob.SearchCollectionMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.widget.span.SearchSpanTextView;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0ZB3, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZB3 extends FrameLayout {
    public SearchSpanTextView a;
    public SearchSpanTextView b;
    public View c;
    public JSONObject d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0ZB3(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJII(boolean z) {
        int i;
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public final void setTextSize(float f) {
        SearchSpanTextView searchSpanTextView = this.a;
        SearchSpanTextView searchSpanTextView2 = null;
        if (searchSpanTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            searchSpanTextView = null;
        }
        searchSpanTextView.setTextSize(f);
        SearchSpanTextView searchSpanTextView3 = this.b;
        if (searchSpanTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
        } else {
            searchSpanTextView2 = searchSpanTextView3;
        }
        searchSpanTextView2.setTextSize(f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchCorrectHeadView", "com_ss_android_ugc_aweme_discover_widget_SearchCorrectHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color);
            SearchSpanTextView searchSpanTextView = this.a;
            SearchSpanTextView searchSpanTextView2 = null;
            if (searchSpanTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
                searchSpanTextView = null;
            }
            searchSpanTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            SearchSpanTextView searchSpanTextView3 = this.b;
            if (searchSpanTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
            } else {
                searchSpanTextView2 = searchSpanTextView3;
            }
            searchSpanTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchCorrectHeadView", "setecol", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setMarginBottom(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        SearchSpanTextView searchSpanTextView = this.a;
        if (searchSpanTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            searchSpanTextView = null;
        }
        SearchSpanTextView searchSpanTextView2 = this.a;
        if (searchSpanTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            searchSpanTextView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = searchSpanTextView2.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.bottomMargin = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchSpanTextView, layoutParams);
        SearchSpanTextView searchSpanTextView3 = this.b;
        if (searchSpanTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
            searchSpanTextView3 = null;
        }
        SearchSpanTextView searchSpanTextView4 = this.b;
        if (searchSpanTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
            searchSpanTextView4 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = searchSpanTextView4.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.bottomMargin = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchSpanTextView3, layoutParams2);
    }

    public final void setMarginTop(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        SearchSpanTextView searchSpanTextView = this.a;
        if (searchSpanTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            searchSpanTextView = null;
        }
        SearchSpanTextView searchSpanTextView2 = this.a;
        if (searchSpanTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            searchSpanTextView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = searchSpanTextView2.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.topMargin = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchSpanTextView, layoutParams);
        SearchSpanTextView searchSpanTextView3 = this.b;
        if (searchSpanTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
            searchSpanTextView3 = null;
        }
        SearchSpanTextView searchSpanTextView4 = this.b;
        if (searchSpanTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
            searchSpanTextView4 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = searchSpanTextView4.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchSpanTextView3, layoutParams2);
    }

    public final void LJ(QueryCorrectInfo info, JSONObject logData) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(logData, "logData");
        this.d = logData;
        String strOptString = logData.optString("search_keyword");
        if (strOptString == null) {
            strOptString = "";
        }
        LIZ(info, strOptString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2));
    }

    public void LJI(QueryCorrectInfo info, String keyword) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        info.getCorrectedLevel();
        EventBusWrapper.post(new C0ZBA(keyword));
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            C0ZB4.LIZ("click", jSONObject);
        } else {
            LJFF(info.getCorrectedLevel(), "click", info.getCorrectedKeyword(), info.getCorrectedKeyword(), info.getRequestId(), info.getSearchId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZB3(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d321d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11a_res_0x7f0ab60d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SearchSpanTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11b_res_0x7f0ab60e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (SearchSpanTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LIZ(final QueryCorrectInfo info, final String originalKeyWord, int i, int i2, int i3) {
        SearchSpanTextView searchSpanTextView;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(originalKeyWord, "originalKeyWord");
        String textColor = info.getTextColor();
        String darkTextColor = info.getDarkTextColor();
        if (textColor != null && darkTextColor != null) {
            if (C0Z8X.LIZ(getContext())) {
                setTextColor(darkTextColor);
            } else {
                setTextColor(textColor);
            }
        }
        setTextSize(info.textSize);
        setMarginBottom(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, info.marginBottom, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setMarginTop(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, info.marginTop, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setVisibility(0);
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = -1;
            layoutParams3.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams3);
        }
        Resources resources = getContext().getResources();
        SearchSpanTextView searchSpanTextView2 = null;
        if (C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            if (info.getCorrectedLevel() == 2) {
                searchSpanTextView = this.a;
                if (searchSpanTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
                    searchSpanTextView = null;
                }
                layoutParams = searchSpanTextView.getLayoutParams();
                if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.gravity = 17;
                }
            } else {
                searchSpanTextView = this.b;
                if (searchSpanTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
                    searchSpanTextView = null;
                }
                layoutParams = searchSpanTextView.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    layoutParams2.gravity = 17;
                }
            }
        }
        if (info.getCorrectedLevel() == 2) {
            SearchSpanTextView searchSpanTextView3 = this.a;
            if (searchSpanTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
                searchSpanTextView3 = null;
            }
            searchSpanTextView3.setVisibility(0);
            SearchSpanTextView searchSpanTextView4 = this.b;
            if (searchSpanTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
                searchSpanTextView4 = null;
            }
            searchSpanTextView4.setVisibility(8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8220);
            sb.append(info.getCorrectedKeyword());
            sb.append((char) 8221);
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C2207708e8(StringBuilderCache.release(sb), i, null, 12), new C2207708e8(originalKeyWord, i2, new ClickableSpan() { // from class: X.0ZB5
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.a.LJI(info, originalKeyWord);
                }
            }, 8));
            String string = resources.getString(R.string.__res_0x7f1179d9, ((C2207708e8) arrayListArrayListOf.get(0)).LIZ, ((C2207708e8) arrayListArrayListOf.get(1)).LIZ);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SearchSpanTextView searchSpanTextView5 = this.a;
            if (searchSpanTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            } else {
                searchSpanTextView2 = searchSpanTextView5;
            }
            searchSpanTextView2.a = -1;
            searchSpanTextView2.b = string;
            searchSpanTextView2.c = arrayListArrayListOf;
            searchSpanTextView2.LJIL();
        } else {
            SearchSpanTextView searchSpanTextView6 = this.a;
            if (searchSpanTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
                searchSpanTextView6 = null;
            }
            searchSpanTextView6.setVisibility(8);
            SearchSpanTextView searchSpanTextView7 = this.b;
            if (searchSpanTextView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
                searchSpanTextView7 = null;
            }
            searchSpanTextView7.setVisibility(0);
            final String correctedKeyword = info.getCorrectedKeyword();
            String str = "";
            if (correctedKeyword == null) {
                correctedKeyword = "";
            }
            C2207708e8[] c2207708e8Arr = new C2207708e8[1];
            String correctedKeyword2 = info.getCorrectedKeyword();
            if (correctedKeyword2 != null) {
                str = correctedKeyword2;
            }
            c2207708e8Arr[0] = new C2207708e8(str, i3, new ClickableSpan() { // from class: X.0ZB5
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.a.LJI(info, correctedKeyword);
                }
            }, 8);
            ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(c2207708e8Arr);
            String string2 = resources.getString(R.string.__res_0x7f117892, ((C2207708e8) arrayListArrayListOf2.get(0)).LIZ);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            SearchSpanTextView searchSpanTextView8 = this.b;
            if (searchSpanTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
            } else {
                searchSpanTextView2 = searchSpanTextView8;
            }
            searchSpanTextView2.a = -1;
            searchSpanTextView2.b = string2;
            searchSpanTextView2.c = arrayListArrayListOf2;
            searchSpanTextView2.LJIL();
        }
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            C0ZB4.LIZ("show", jSONObject);
        } else {
            LJFF(info.getCorrectedLevel(), "show", info.getCorrectedKeyword(), originalKeyWord, info.getRequestId(), info.getSearchId());
        }
    }

    public void LJFF(int i, String actionType, String str, String str2, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (i == 2) {
            str5 = "strong";
        } else {
            str5 = "weak";
        }
        SearchCollectionMobEvent searchCollectionMobEvent = new SearchCollectionMobEvent();
        searchCollectionMobEvent.LJJJJI(actionType);
        searchCollectionMobEvent.LJJLL(str4);
        searchCollectionMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(str3));
        searchCollectionMobEvent.LJJI("correction_type", str5);
        searchCollectionMobEvent.LJJI("corrected_keyword", str);
        searchCollectionMobEvent.LJJI("original_keyword", str2);
        searchCollectionMobEvent.post();
    }

    public final void LIZIZ(QueryCorrectInfo info, String originalKeyWord, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(originalKeyWord, "originalKeyWord");
        SearchSpanTextView searchSpanTextView = this.a;
        SearchSpanTextView searchSpanTextView2 = null;
        if (searchSpanTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectStrong");
            searchSpanTextView = null;
        }
        searchSpanTextView.setTextColor(i4);
        SearchSpanTextView searchSpanTextView3 = this.b;
        if (searchSpanTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCorrectWeak");
        } else {
            searchSpanTextView2 = searchSpanTextView3;
        }
        searchSpanTextView2.setTextColor(i5);
        LIZ(info, originalKeyWord, i, i2, i3);
    }
}
