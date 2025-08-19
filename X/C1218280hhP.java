package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218280hhP extends Fragment implements SceneInterface {
    public static final /* synthetic */ int g = 0;
    public FrameLayout c;
    public HunterContainerView d;
    public View e;
    public int f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/alien_card/template/profilepage/AlienCardProfileLynxFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AlienCardProfileLynxFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int iIntValue;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        WindowInsetsCompat rootWindowInsets;
        Insets insets;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()))) != null && (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.statusBars())) != null && (numValueOf = Integer.valueOf(insets.top)) != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        this.f = iIntValue;
        FrameLayout frameLayout = new FrameLayout(inflater.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(-1, -1));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.BGPrimary);
        } else if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        this.c = frameLayout;
        View view = new View(inflater.getContext());
        view.setVisibility(8);
        this.e = view;
        FrameLayout frameLayout2 = this.c;
        if (frameLayout2 != null) {
            frameLayout2.addView(view, new ViewGroup.LayoutParams(-1, this.f));
        }
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HunterContainerView hunterContainerView = new HunterContainerView(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hunterContainerView, new ViewGroup.MarginLayoutParams(-1, -1));
        hunterContainerView.setVisibility(8);
        this.d = hunterContainerView;
        FrameLayout frameLayout3 = this.c;
        if (frameLayout3 != null) {
            frameLayout3.addView(hunterContainerView);
        }
        return this.c;
    }
}
