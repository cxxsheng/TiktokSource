package X;

import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.09Ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2390109Ia extends RecyclerView.ViewHolder implements OIDisplayListener {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final Fragment a;
    public final C2392609Iz b;
    public final DuxTextView c;
    public final DuxImageView d;
    public EntItemStruct e;
    public String f;

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final C09HI h2() {
        return (C09HI) this.b.LIZIZ(g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2390109Ia.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        EntItemBaseInfo baseInfo;
        String title;
        EntItemStruct entItemStruct = this.e;
        if (entItemStruct == null || (baseInfo = entItemStruct.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
            return String.valueOf(hashCode());
        }
        return title;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2390109Ia(ViewGroup parent, Fragment fragment) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2378, parent, false));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = fragment;
        this.b = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 15));
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nxi);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nxg);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String strValueOf;
        String str;
        String title;
        String str2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        EntItemStruct entItemStruct = this.e;
        if (entItemStruct == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kingkong");
        EntItemBaseInfo baseInfo = entItemStruct.getBaseInfo();
        if (baseInfo == null || (strValueOf = baseInfo.getTitle()) == null) {
            strValueOf = String.valueOf(hashCode());
        }
        sb.append(strValueOf);
        String strRelease = StringBuilderCache.release(sb);
        C09HI c09hiH2 = h2();
        if (c09hiH2 != null && !c09hiH2.al1(strRelease)) {
            return;
        }
        C09HI c09hiH22 = h2();
        if (c09hiH22 != null) {
            c09hiH22.bl1(strRelease);
        }
        if (getAdapterPosition() < 0) {
            return;
        }
        C09HI c09hiH23 = h2();
        String str3 = null;
        if (c09hiH23 != null) {
            str = c09hiH23.g;
        } else {
            str = null;
        }
        EntItemBaseInfo baseInfo2 = entItemStruct.getBaseInfo();
        if (baseInfo2 != null) {
            title = baseInfo2.getTitle();
        } else {
            title = null;
        }
        C09HI c09hiH24 = h2();
        if (c09hiH24 != null) {
            str2 = c09hiH24.h;
        } else {
            str2 = null;
        }
        int adapterPosition = getAdapterPosition() + 1;
        C09HI c09hiH25 = h2();
        if (c09hiH25 != null) {
            str3 = c09hiH25.a;
        }
        TrackUtils.LJ(Integer.valueOf(adapterPosition), str, title, str2, str3, null);
    }
}
