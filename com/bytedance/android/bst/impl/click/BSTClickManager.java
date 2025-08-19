package com.bytedance.android.bst.impl.click;

import X.C1CYQ;
import X.C1F25;
import X.C1F26;
import X.C1F29;
import X.C1F2A;
import X.C1F2T;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.impl.alogemit.ParamsMergeStrategy;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.inner.ErrorCodeReportKt;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BSTClickManager {
    public final C1F29 LIZ = new C1F29(this);
    public final PipelineManager LIZIZ;

    public BSTClickManager(PipelineManager pipelineManager) {
        this.LIZIZ = pipelineManager;
    }

    public final void LIZIZ(BstItem bstItem) {
        String str;
        BtmItem btmItemBuild;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = bstItem.LJ;
        if (str2 != null && str2.length() != 0) {
            str = bstItem.LJ;
            if (str == null) {
                Intrinsics.throwNpe();
            }
        } else {
            str = "shopping";
        }
        C1F2A c1f2a = new C1F2A(str);
        BtmItemBuilder btmItemBuilder = bstItem.LIZIZ;
        if (btmItemBuilder == null || (btmItemBuild = btmItemBuilder.build()) == null) {
            BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(bstItem.LIZJ(), null);
            btmItemBuilder2.withView(bstItem.LJIIIIZZ);
            btmItemBuild = btmItemBuilder2.build();
        }
        linkedHashMap.put("btm_id", BtmSDK.INSTANCE.obtainEventBtmParams(btmItemBuild));
        this.LIZIZ.LIZ.LIZIZ(C1F25.LIZ(EventType.INSTANCE.getCLICK(), UtilsKt.LIZ(), new C1F26(bstItem.LIZJ(), c1f2a, SettingsManager.LIZJ(c1f2a)), ParamsMergeStrategy.EXTRA_INNER_BASE, linkedHashMap, new HashMap(), bstItem.LIZIZ()));
    }

    public final void LIZ(ClickCatchTask clickCatchTask) {
        BSTNode value;
        clickCatchTask.run();
        if (clickCatchTask.LIZIZ() == null) {
            ErrorCodeReportKt.LJII(clickCatchTask);
            ExtKt.LIZJ("BSTClickManager", new ALambdaS870S0100000_39(clickCatchTask, 1));
            return;
        }
        Activity activity = ExtKt.getActivity(clickCatchTask.d);
        if (activity == null) {
            ExtKt.LIZJ("BSTClickManager", AFLambdaS348S0000000_50.get$arr$(34));
            ErrorCodeReportKt.LIZLLL(clickCatchTask);
            return;
        }
        Pipeline pipelineLJFF = this.LIZIZ.LJFF(clickCatchTask.d);
        ExtKt.LIZJ("BSTClickManager", new ALambdaS564S0200000_39(clickCatchTask, pipelineLJFF, 1));
        if (clickCatchTask.a != null && clickCatchTask.b != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(clickCatchTask);
            sb.append(" submitClickTask,but pipeline is null");
            ExtKt.LIZ(StringBuilderCache.release(sb), new ALambdaS870S0100000_39(pipelineLJFF, 3));
            if (pipelineLJFF == null) {
                ErrorCodeReportKt.LJFF(clickCatchTask);
                C1F2T c1f2t = this.LIZIZ.LIZJ.get(activity);
                if (c1f2t != null && c1f2t.LIZIZ) {
                    if (clickCatchTask.a == null) {
                        ExtKt.bstLog("DaemonService", "onClickEvent boundBtmView is null");
                    }
                    View view = clickCatchTask.a;
                    if (view != null) {
                        Iterator<Map.Entry<WeakReference<View>, BSTNode>> it = c1f2t.LIZ.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry<WeakReference<View>, BSTNode> next = it.next();
                                if (Intrinsics.areEqual(next.getKey().get(), view)) {
                                    value = next.getValue();
                                    break;
                                }
                            } else {
                                value = null;
                                break;
                            }
                        }
                        BSTNode bSTNode = value;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onClickEvent find bst node: ");
                        sb2.append(bSTNode);
                        ExtKt.bstLog("DaemonService", StringBuilderCache.release(sb2));
                        C1CYQ c1cyqLIZIZ = clickCatchTask.LIZIZ();
                        if (c1cyqLIZIZ == null) {
                            ExtKt.bstLog("DaemonService", "onClickEvent result is null");
                            return;
                        }
                        if (bSTNode != null) {
                            if (bSTNode.LIZ(clickCatchTask)) {
                                bSTNode.LJI(c1cyqLIZIZ);
                                return;
                            } else {
                                ExtKt.bstLog("DaemonService", "onClickEvent node no need track click!");
                                return;
                            }
                        }
                        ErrorCodeReportKt.LJ(true, clickCatchTask, null);
                        return;
                    }
                    return;
                }
                return;
            }
            pipelineLJFF.onClickEvent(clickCatchTask);
            return;
        }
        ExtKt.LIZJ("BSTClickManager", new ALambdaS870S0100000_39(clickCatchTask, 2));
        ErrorCodeReportKt.LJI(clickCatchTask);
    }
}
