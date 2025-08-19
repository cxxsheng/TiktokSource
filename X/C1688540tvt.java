package X;

import android.text.Layout;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.TitleOpt;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0tvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688540tvt extends AbstractC2204171B8i {
    public final InterfaceC1688340tvZ a;

    public C1688540tvt(InterfaceC1688340tvZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        TextView textView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        View rootView = getRootView();
        if (rootView instanceof TextView) {
            textView = (TextView) rootView;
            if (textView != null) {
                textView.setText(this.a.LIZ(aweme));
            }
        } else {
            textView = null;
        }
        this.a.LIZLLL(aweme, textView);
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View rootView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        if (!this.a.LJFF() && (rootView = getRootView()) != null) {
            rootView.setVisibility(0);
        }
        View rootView2 = getRootView();
        if ((rootView2 instanceof TextView) && (textView = (TextView) rootView2) != null) {
            Float fLJIIIZ = this.a.LJIIIZ();
            if (fLJIIIZ != null) {
                textView.setTextSize(fLJIIIZ.floatValue());
            }
            if (JXHomePageC2UIExp.LIZ()) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        String aid;
        TextView textView;
        Layout layout;
        final boolean z;
        final String strReplace$default;
        final int length;
        final String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        String str2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState);
        C1688560tvv c1688560tvvLIZ = C1688550tvu.LIZ(MLVideoChannelType.ORIGIN.getValue());
        Aweme aweme = getAweme();
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(c1688560tvvLIZ.LIZ, aid)) {
            View rootView = getRootView();
            if (rootView instanceof TextView) {
                textView = (TextView) rootView;
            } else {
                textView = null;
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null && textView != null && (layout = textView.getLayout()) != null) {
                Iterable iterableUntil = RangesKt___RangesKt.until(0, layout.getLineCount());
                if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                    z = true;
                    strReplace$default = textView.getText().toString();
                } else {
                    Iterator<Integer> it = iterableUntil.iterator();
                    while (it.hasNext()) {
                        if (layout.getEllipsisCount(((IntIterator) it).nextInt()) != 0) {
                            z = false;
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(layout.getText().toString(), "\ufeff", "", false, 4, (Object) null);
                            break;
                        }
                    }
                    z = true;
                    strReplace$default = textView.getText().toString();
                }
                final String strLIZ = this.a.LIZ(aweme2);
                String strLIZ2 = this.a.LIZ(aweme2);
                if (strLIZ2 != null) {
                    length = strLIZ2.length();
                } else {
                    length = 0;
                }
                final int length2 = strReplace$default.length();
                String strLJIIIZ = CardUIUtilsKt.LJIIIZ(aweme2);
                if (((Boolean) TitleOpt.LIZ.getValue()).booleanValue() && (str2 = aweme2.itemTitle) != null && str2.length() > 0 && Intrinsics.areEqual(strLJIIIZ, aweme2.itemTitle)) {
                    str = MiPushMessage.KEY_TITLE;
                } else {
                    ChanFeedVideoStruct chanFeedVideoStruct2 = aweme2.chanFeedVideo;
                    if (chanFeedVideoStruct2 != null) {
                        str3 = chanFeedVideoStruct2.desc;
                    }
                    if (!Intrinsics.areEqual(strLJIIIZ, str3) || (chanFeedVideoStruct = aweme2.chanFeedVideo) == null || (str = chanFeedVideoStruct.descSource) == null) {
                        str = "";
                    }
                }
                aweme2.putOtherParams("ML_VIDEO_TITLE_MOB_DATA", new Object(length, length2, strLIZ, strReplace$default, str, z) { // from class: X.0Rov
                    public final String LIZ;
                    public final String LIZIZ;
                    public final int LIZJ;
                    public final int LIZLLL;
                    public final String LJ;
                    public final boolean LJFF;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C711580Rov)) {
                            return false;
                        }
                        C711580Rov c711580Rov = (C711580Rov) obj;
                        return Intrinsics.areEqual(this.LIZ, c711580Rov.LIZ) && Intrinsics.areEqual(this.LIZIZ, c711580Rov.LIZIZ) && this.LIZJ == c711580Rov.LIZJ && this.LIZLLL == c711580Rov.LIZLLL && Intrinsics.areEqual(this.LJ, c711580Rov.LJ) && this.LJFF == c711580Rov.LJFF;
                    }

                    public final int hashCode() {
                        String str4 = this.LIZ;
                        int iHashCode = (str4 == null ? 0 : str4.hashCode()) * 31;
                        String str5 = this.LIZIZ;
                        return ((((((((iHashCode + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TitleMobData(title=");
                        sb.append(this.LIZ);
                        sb.append(", displayTitle=");
                        sb.append(this.LIZIZ);
                        sb.append(", count=");
                        sb.append(this.LIZJ);
                        sb.append(", displayCount=");
                        sb.append(this.LIZLLL);
                        sb.append(", titleSource=");
                        sb.append(this.LJ);
                        sb.append(", isComplete=");
                        sb.append(this.LJFF);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "titleSource");
                        this.LIZ = strLIZ;
                        this.LIZIZ = strReplace$default;
                        this.LIZJ = length;
                        this.LIZLLL = length2;
                        this.LJ = str;
                        this.LJFF = z;
                    }
                });
            }
        }
    }
}
