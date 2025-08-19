package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.PrivateSessionManageFragment$initBubbleManager$1;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.bubbleguide.PrivateFragmentBubbleGuideManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.bubbleguide.PrivateSessionManageBubbleGuide;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.PrivateChatManagerRootComponent;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835830xlS extends IMBaseFragment {
    public final Map<Integer, View> g;
    public boolean h;
    public String j;
    public final String k;
    public PrivateFragmentBubbleGuideManager l;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "PrivateSessionManagerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1835;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/fansgroup/unreadsessions/PrivateSessionManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivateSessionManageFragment";
    }

    public C1835830xlS() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        C06SA c06sa = this.c;
        if (c06sa != null) {
            c06sa.x(-9999, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.g).clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        boolean z;
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_data_complete");
        } else {
            z = false;
        }
        this.h = z;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("enter_from")) == null) {
            string = "";
        }
        this.j = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.getString("enter_method");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        BaseImComponent privateChatManagerRootComponent = new PrivateChatManagerRootComponent(this, this.h, this.j, this.k, this.c);
        privateChatManagerRootComponent.LJIILLIIL(privateChatManagerRootComponent);
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PrivateFragmentBubbleGuideManager privateFragmentBubbleGuideManager = new PrivateFragmentBubbleGuideManager(viewRequireView, new PrivateSessionManageFragment$initBubbleManager$1(this));
        this.l = privateFragmentBubbleGuideManager;
        final View view = privateFragmentBubbleGuideManager.LIZ;
        privateFragmentBubbleGuideManager.LIZJ.add(new AbstractC1835890xlY(view) { // from class: X.0xn8
            public final View LIZJ;

            @Override // X.InterfaceC1835880xlX
            public final Long LIZ() {
                return null;
            }

            @Override // X.InterfaceC1835880xlX
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1835880xlX
            public final void LJ() {
            }

            @Override // X.InterfaceC1835880xlX
            public final String getKey() {
                return "KEY_BATCH_REPLY_BUBBLE";
            }

            @Override // X.InterfaceC1835880xlX
            public final int getPriority() {
                return 2;
            }

            @Override // X.InterfaceC1835880xlX
            public final Long LIZIZ() {
                return 1L;
            }

            @Override // X.InterfaceC1835880xlX
            public final void LIZLLL() {
                Activity activity;
                DmtTextView rightTexView = ((ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.lec)).getRightTexView();
                Context context = this.LIZJ.getContext();
                DuxPopover duxPopoverBuild = null;
                if (context instanceof FragmentActivity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity != null) {
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.LJIILL = R.string.__res_0x7f11467c;
                    builder.setOutSideTouchable(true);
                    builder.setAutoDismissDelayMillis(5000L);
                    duxPopoverBuild = builder.build();
                }
                if (rightTexView != null && duxPopoverBuild != null && !duxPopoverBuild.isShowing()) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(rightTexView, iArr);
                    int measuredWidth = (iArr[0] - duxPopoverBuild.getMeasuredWidth()) + rightTexView.getMeasuredWidth() + UnitUtils.dp2px(16.0d);
                    int measuredHeight = (iArr[1] + rightTexView.getMeasuredHeight()) - UnitUtils.dp2px(7.0d);
                    float measuredWidth2 = (iArr[0] + rightTexView.getMeasuredWidth()) - UnitUtils.dp2px(28.0d);
                    UnitUtils.dp2px(16.0d);
                    duxPopoverBuild.LJIILL(measuredWidth2, 80, measuredWidth, measuredHeight, rightTexView);
                }
                C1435805cv.LIZ(this.LIZJ, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114290));
            }

            {
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.LIZJ = view;
            }
        });
        privateFragmentBubbleGuideManager.LIZJ.add(new PrivateSessionManageBubbleGuide(privateFragmentBubbleGuideManager.LIZ));
        TimonTransmit.android_view_View_postDelayed(requireView(), new Runnable() { // from class: X.0xlW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                long jLongValue;
                long jLongValue2;
                PrivateFragmentBubbleGuideManager privateFragmentBubbleGuideManager2 = this.a.l;
                if (privateFragmentBubbleGuideManager2 != null && !privateFragmentBubbleGuideManager2.LIZLLL) {
                    Iterator<AbstractC1835890xlY> it = privateFragmentBubbleGuideManager2.LIZJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        AbstractC1835890xlY next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        AbstractC1835890xlY abstractC1835890xlY = next;
                        if (abstractC1835890xlY.LIZJ()) {
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            String key = abstractC1835890xlY.getKey();
                            c1754050vdYLJ.getClass();
                            if (TextUtils.isEmpty(key)) {
                                i = 0;
                            } else {
                                Keva keva = c1754050vdYLJ.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("count_");
                                sb.append(key);
                                i = keva.getInt(StringBuilderCache.release(sb), 0);
                            }
                            abstractC1835890xlY.LIZIZ = i;
                            Long lLIZIZ = abstractC1835890xlY.LIZIZ();
                            if (lLIZIZ != null) {
                                jLongValue = lLIZIZ.longValue();
                            } else {
                                jLongValue = Long.MAX_VALUE;
                            }
                            if (jLongValue > abstractC1835890xlY.LIZIZ) {
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                Long lLIZ = abstractC1835890xlY.LIZ();
                                long j = 0;
                                if (lLIZ != null) {
                                    jLongValue2 = lLIZ.longValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                long millis = timeUnit.toMillis(jLongValue2);
                                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                                String key2 = abstractC1835890xlY.getKey();
                                c1754050vdYLJ2.getClass();
                                if (!TextUtils.isEmpty(key2)) {
                                    Keva keva2 = c1754050vdYLJ2.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("time_");
                                    sb2.append(key2);
                                    j = keva2.getLong(StringBuilderCache.release(sb2), 0L);
                                }
                                abstractC1835890xlY.LIZ = j;
                                if (System.currentTimeMillis() - abstractC1835890xlY.LIZ >= millis) {
                                    privateFragmentBubbleGuideManager2.LIZLLL = true;
                                    if (privateFragmentBubbleGuideManager2.LIZIZ.invoke().booleanValue()) {
                                        abstractC1835890xlY.LIZLLL();
                                        C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
                                        String key3 = abstractC1835890xlY.getKey();
                                        int i2 = abstractC1835890xlY.LIZIZ + 1;
                                        c1754050vdYLJ3.getClass();
                                        if (!TextUtils.isEmpty(key3)) {
                                            Keva keva3 = c1754050vdYLJ3.LIZ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("count_");
                                            sb3.append(key3);
                                            keva3.storeInt(StringBuilderCache.release(sb3), i2);
                                        }
                                        C1754050vdY c1754050vdYLJ4 = C1754050vdY.LJ();
                                        String key4 = abstractC1835890xlY.getKey();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        c1754050vdYLJ4.getClass();
                                        if (!TextUtils.isEmpty(key4)) {
                                            Keva keva4 = c1754050vdYLJ4.LIZ;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("time_");
                                            sb4.append(key4);
                                            keva4.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis);
                                        }
                                        abstractC1835890xlY.LJ();
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }, 800L);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    public C1835830xlS(C06SA c06sa) {
        super(c06sa, null);
        this.g = new LinkedHashMap();
        this.j = "";
        this.k = "";
    }
}
