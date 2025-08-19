package X;

import Y.ACListenerS2S0210000_6;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.SearchAiNativeWrapLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205900hNR {
    public static final /* synthetic */ int LIZ = 0;

    public static C1065003zJ LIZIZ(C887370Ykm view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int childCount = view.getChildCount();
        C1065003zJ c1065003zJ = null;
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(view, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1065003zJ) {
                c1065003zJ = (C1065003zJ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return c1065003zJ;
    }

    public static void LJ(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int childCount = frameLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1044803w3) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1044703w2) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, (View) it.next());
        }
    }

    public static View LIZLLL(FrameLayout frameLayout, Class cls) {
        View view = null;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i);
                if (cls.isInstance(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                    view = (View) cls.cast(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
        return view;
    }

    public static void LIZ(View view, FrameLayout cardView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        if (view instanceof C1214220har) {
            ((ViewGroup) view).addView(cardView);
            return;
        }
        if (view instanceof C887370Ykm) {
            C1065003zJ c1065003zJLIZIZ = LIZIZ((C887370Ykm) view);
            if (c1065003zJLIZIZ == null) {
                return;
            }
            c1065003zJLIZIZ.addView(cardView);
            return;
        }
        if (!(view instanceof SearchAiNativeWrapLayout)) {
            return;
        }
        ((ViewGroup) view).addView(cardView);
    }

    public static View LIZJ(View view, Class clazz) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (view instanceof C1214220har) {
            return LIZLLL((FrameLayout) view, clazz);
        }
        if (view instanceof C887370Ykm) {
            return LIZLLL(LIZIZ((C887370Ykm) view), clazz);
        }
        if (view instanceof SearchAiNativeWrapLayout) {
            return LIZLLL((FrameLayout) view, clazz);
        }
        return null;
    }

    public static void LJFF(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof C1214220har) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS2S0210000_6);
            return;
        }
        if (view instanceof C887370Ykm) {
            C1065003zJ c1065003zJLIZIZ = LIZIZ((C887370Ykm) view);
            if (c1065003zJLIZIZ == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1065003zJLIZIZ, aCListenerS2S0210000_6);
            return;
        }
        if (!(view instanceof SearchAiNativeWrapLayout)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS2S0210000_6);
    }
}
