package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.C0C62;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C309360Bxj;
import X.C312290C5w;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.voicechat.util.VoiceInteractSceneUtil;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VoiceInteractSceneDialog extends CommonBottomDialog {
    public final CompositeDisposable compositeDisposable;
    public final Context ctx;
    public final DataCenter dataCenter;
    public final Function0<Unit> dismissCallback;
    public final boolean isLinkOn;
    public final C1627510sLS roomContext;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4345;
    }

    private final void logChorusAnchorSwitchModeIconClick() {
        HashMap map = new HashMap();
        VoiceInteractSceneUtil.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_anchor_switch_mode_icon_click", map, IRoom.class);
    }

    private final void updateSelectViewState() {
        int i;
        Integer numValueOf;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = C309360Bxj.LJII(this.roomContext).LJJ();
        if (interfaceC1702406epLJJ2 != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
            i = c312290C5wLJJIII2.LIZ;
        } else {
            i = 0;
        }
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLJJIII.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (i != 5) {
            if (i == 9) {
                if (numValueOf != null && numValueOf.intValue() == 61) {
                    UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.nyv));
                    View viewFindViewById = findViewById(R.id.nyw);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942c));
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b249));
                    LiveAccessibilityHelper.LIZ(viewFindViewById, StringBuilderCache.release(sb));
                    View viewFindViewById2 = findViewById(R.id.n2k);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942e));
                    sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b248));
                    LiveAccessibilityHelper.LIZ(viewFindViewById2, StringBuilderCache.release(sb2));
                    View viewFindViewById3 = findViewById(R.id.dga);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942e));
                    sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b252));
                    LiveAccessibilityHelper.LIZ(viewFindViewById3, StringBuilderCache.release(sb3));
                } else {
                    UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.nzk));
                    View viewFindViewById4 = findViewById(R.id.n2k);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942c));
                    sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b248));
                    LiveAccessibilityHelper.LIZ(viewFindViewById4, StringBuilderCache.release(sb4));
                    View viewFindViewById5 = findViewById(R.id.dga);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942e));
                    sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b252));
                    LiveAccessibilityHelper.LIZ(viewFindViewById5, StringBuilderCache.release(sb5));
                    View viewFindViewById6 = findViewById(R.id.nyw);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942e));
                    sb6.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b249));
                    LiveAccessibilityHelper.LIZ(viewFindViewById6, StringBuilderCache.release(sb6));
                }
            }
        } else {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.dfg));
            View viewFindViewById7 = findViewById(R.id.dga);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942c));
            sb7.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b252));
            LiveAccessibilityHelper.LIZ(viewFindViewById7, StringBuilderCache.release(sb7));
            View viewFindViewById8 = findViewById(R.id.n2k);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942e));
            sb8.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b248));
            LiveAccessibilityHelper.LIZ(viewFindViewById8, StringBuilderCache.release(sb8));
            View viewFindViewById9 = findViewById(R.id.nyw);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(C1621630sBy.LJJIII(R.string.__res_0x7f11942e));
            sb9.append(C1621630sBy.LJJIII(R.string.__res_0x7f11b249));
            LiveAccessibilityHelper.LIZ(viewFindViewById9, StringBuilderCache.release(sb9));
        }
        Map sceneViews = MapsKt__MapsKt.mapOf(TuplesKt.to(5, findViewById(R.id.dga)), TuplesKt.to(9, findViewById(R.id.n2k)));
        Intrinsics.checkNotNullParameter(sceneViews, "sceneViews");
        if (!C0Q6W.LLD()) {
            if (i != 5) {
                if (i != 9) {
                    if (i == 10) {
                        View view = (View) sceneViews.get(5);
                        if (view != null) {
                            view.setAlpha(0.6f);
                        }
                        View view2 = (View) sceneViews.get(9);
                        if (view2 != null) {
                            view2.setAlpha(0.6f);
                        }
                        View view3 = (View) sceneViews.get(10);
                        if (view3 != null) {
                            view3.setAlpha(1.0f);
                            return;
                        }
                        return;
                    }
                    return;
                }
                View view4 = (View) sceneViews.get(5);
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
                View view5 = (View) sceneViews.get(9);
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                View view6 = (View) sceneViews.get(10);
                if (view6 == null) {
                    return;
                }
                view6.setAlpha(0.6f);
                return;
            }
            View view7 = (View) sceneViews.get(5);
            if (view7 != null) {
                view7.setAlpha(1.0f);
            }
            View view8 = (View) sceneViews.get(9);
            if (view8 != null) {
                view8.setAlpha(1.0f);
            }
            View view9 = (View) sceneViews.get(10);
            if (view9 == null) {
                return;
            }
            view9.setAlpha(0.6f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
    
        r6 = 0;
     */
    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.dialog.VoiceInteractSceneDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceInteractSceneDialog(int i, Context ctx, C1627510sLS c1627510sLS, DataCenter dataCenter, CompositeDisposable compositeDisposable) {
        boolean z;
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.ctx = ctx;
        this.roomContext = c1627510sLS;
        this.dataCenter = dataCenter;
        this.compositeDisposable = compositeDisposable;
        if (i == 8) {
            z = true;
        } else {
            z = false;
        }
        this.isLinkOn = z;
        this.dismissCallback = new ALambdaS837S0100000_6(this, 130);
    }
}
