package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.DoubleSpeedPlaybackExperiment;
import com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871860Y2b {
    public static final Integer[] LIZ = {Integer.valueOf(R.id.oe4), Integer.valueOf(R.id._4cs_res_0x7f0ac519), Integer.valueOf(R.id.ruu), Integer.valueOf(R.id.rd1), Integer.valueOf(R.id.xid), Integer.valueOf(R.id.w88), Integer.valueOf(R.id.xdt)};

    public static final String LIZ(View view) {
        Object objCreateFailure;
        if (view == null) {
            return "null";
        }
        String simpleName = view.getClass().getSimpleName();
        try {
            objCreateFailure = view.getResources().getResourceEntryName(view.getId());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.dou30", "gstr2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(simpleName);
        sb.append('_');
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "0";
        }
        sb.append((String) objCreateFailure);
        sb.append('_');
        sb.append(view.hashCode());
        return sb.toString();
    }

    @JvmStatic
    public static final void LIZIZ(View itemView) {
        View view;
        InterfaceC860190Xi2 interfaceC860190Xi2;
        List list;
        View view2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Object tag = itemView.getTag(R.id.w6v);
        if ((tag instanceof ViewGroup) && (view = (View) tag) != null) {
            Object tag2 = itemView.getTag(R.id.w6y);
            if (tag2 instanceof InterfaceC860190Xi2) {
                interfaceC860190Xi2 = (InterfaceC860190Xi2) tag2;
            } else {
                interfaceC860190Xi2 = null;
            }
            if (interfaceC860190Xi2 != null) {
                interfaceC860190Xi2.LIZ(false);
            }
            view.setVisibility(8);
            Object tag3 = itemView.getTag(R.id.w61);
            if ((tag3 instanceof List) && (list = (List) tag3) != null) {
                for (Object obj : list) {
                    if ((obj instanceof View) && (view2 = (View) obj) != null) {
                        view2.setVisibility(0);
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final boolean LIZJ(float f, float f2, C0YWY playVideoHelper, Aweme aweme, C871920Y2h ep, LongPressLayout pressLayout, View itemView, int i, InterfaceC860190Xi2 speedOnCallback) {
        int i2;
        boolean z;
        boolean z2;
        Integer numValueOf;
        CharSequence charSequenceSubstringSafely;
        Collection<View> collection;
        View viewInflate;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        Pair pair;
        Collection collection2;
        Intrinsics.checkNotNullParameter(playVideoHelper, "playVideoHelper");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(ep, "ep");
        Intrinsics.checkNotNullParameter(pressLayout, "pressLayout");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(speedOnCallback, "speedOnCallback");
        int width = pressLayout.getWidth();
        int height = pressLayout.getHeight();
        if (width > height) {
            i2 = 60;
        } else {
            i2 = 50;
        }
        Intrinsics.checkNotNullExpressionValue(pressLayout.getResources(), "getResources(...)");
        double d = 0.5f;
        int i4 = (int) ((i2 * r1.getDisplayMetrics().density) + d);
        if (f >= 0.0f && (f < i4 || f >= width - i4)) {
            z = true;
        } else {
            z = false;
        }
        if (C0Y4Z.LJFF(aweme) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        IPlayerManager iPlayerManager = playVideoHelper.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewType:");
        sb.append(DoubleSpeedPlaybackHelper.LJFF(Integer.valueOf(i)));
        sb.append(" lastX:");
        sb.append(f);
        sb.append(" width:");
        sb.append(width);
        sb.append(" xOK:");
        sb.append(z);
        sb.append("(0-");
        sb.append(i4);
        sb.append(", ");
        sb.append(width - i4);
        sb.append('-');
        sb.append(width);
        sb.append(") paidVideo:");
        sb.append(z2);
        sb.append(" player:");
        if (iPlayerManager != null) {
            numValueOf = Integer.valueOf(iPlayerManager.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" aweme:");
        StringBuilder sb2 = StringBuilderCache.get();
        String desc = aweme.getDesc();
        if (desc != null) {
            charSequenceSubstringSafely = FeedDescExternalKt.substringSafely(desc, 0, 8);
        } else {
            charSequenceSubstringSafely = null;
        }
        sb2.append((Object) charSequenceSubstringSafely);
        sb2.append('_');
        sb2.append(aweme.getAid());
        sb2.append('_');
        sb2.append(aweme.hashCode());
        sb2.append((char) 9483);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilderCache.release(sb);
        if (f < 0.0f || f2 < 0.0f || width < f || height < f2 || !z || z2 || iPlayerManager == null || !aweme.isAd() || !DoubleSpeedPlaybackExperiment.INSTANCE.isOpen()) {
            return false;
        }
        Object tag = itemView.getTag(R.id.w6w);
        if ((tag instanceof Pair) && (pair = (Pair) tag) != null && (collection2 = (List) pair.getSecond()) != null && Intrinsics.areEqual(pair.getFirst(), aweme)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tagViews:");
            sb3.append(CollectionsKt___CollectionsKt.joinToString$default(collection2, null, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(32), 31, null));
            StringBuilderCache.release(sb3);
            collection = collection2;
        } else {
            ArrayList arrayList = new ArrayList();
            Integer[] numArr = LIZ;
            int i5 = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, numArr[i5].intValue());
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                i5++;
            } while (i5 < 7);
            itemView.setTag(R.id.w6w, new Pair(aweme, arrayList));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("findViews:");
            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(31), 31, null));
            StringBuilderCache.release(sb4);
            collection = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (View view : collection) {
            if (view.getVisibility() == 0) {
                arrayList2.add(view);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(8);
        }
        itemView.setTag(R.id.w61, arrayList2);
        itemView.setTag(R.id.w6y, speedOnCallback);
        speedOnCallback.LIZ(true);
        Object tag2 = itemView.getTag(R.id.w6v);
        if (!(tag2 instanceof ViewGroup) || (viewInflate = (View) tag2) == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y___res_0x7f0aa4f8);
            if (viewStub != null && (viewStub.getParent() instanceof ViewGroup)) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d2faa);
                viewInflate = viewStub.inflate();
                if (!(viewInflate instanceof ViewGroup)) {
                    viewInflate = null;
                }
                itemView.setTag(R.id.w6v, viewInflate);
                if (viewInflate == null) {
                    return true;
                }
            } else {
                return true;
            }
        }
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i == 17) {
                Intrinsics.checkNotNullExpressionValue(viewInflate.getResources(), "getResources(...)");
                i3 = (int) ((10 * r3.getDisplayMetrics().density) + d);
            } else {
                i3 = 0;
            }
            marginLayoutParams.bottomMargin = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, marginLayoutParams);
        }
        viewInflate.setVisibility(0);
        return true;
    }
}
