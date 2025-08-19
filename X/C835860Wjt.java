package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0Wjt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835860Wjt {
    public static final /* synthetic */ int LIZ = 0;

    public static CoroutineScope LIZIZ() {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(completableJobSupervisorJob$default).plus(new C373610Ee4(CoroutineExceptionHandler.Key)));
    }

    public static int LIZJ(Integer num) {
        int i = 3;
        if (num != null) {
            if (num.intValue() != -1 && num.intValue() != 1) {
                if (num != null) {
                    if (num.intValue() != 2 && num.intValue() != 3) {
                        i = 4;
                        if (num.intValue() != 4) {
                            return 0;
                        }
                    } else {
                        return 2;
                    }
                } else {
                    return 0;
                }
            }
            return i;
        }
        return 0;
    }

    public static void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public static List LIZ(ContextProviderFactory providerFactory, List bridgeProviders) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bridgeProviders, "bridgeProviders");
        ArrayList arrayList = new ArrayList();
        Iterator it = bridgeProviders.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((IBridgeMethodProvider) it.next()).createBridges(providerFactory).iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        return arrayList;
    }

    public static void LJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(i);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                LJ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public static void LJFF(String message, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Toast toast = new Toast(context);
        toast.setGravity(17, 0, 0);
        Drawable drawableMutate = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d280f, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b)).setText(message);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zvw);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b8f);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            if (drawableMutate != null) {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
            }
        }
        imageView.setImageDrawable(drawableMutate);
        toast.setView(viewInflate);
        toast.setDuration(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }
}
