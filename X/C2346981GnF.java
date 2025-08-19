package X;

import X.C2346981GnF;
import X.C2347031GnK;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelper$switchAction$1;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1GnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346981GnF {
    public final TextView LIZ;
    public final C2347021GnJ LIZIZ;
    public final Map<String, String> LIZJ;
    public final View.OnClickListener LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final C622090OLk LJI;
    public int LJII;
    public final TitleSwitchHelper$switchAction$1 LJIIIIZZ;

    public final void LIZIZ() {
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIIZZ);
        if (ViewCompat.isAttachedToWindow(this.LIZ)) {
            transmitHandler.postDelayed(this.LJIIIIZZ, this.LIZIZ.LIZ() * 1000);
        }
    }

    public final void LIZ(C2347031GnK c2347031GnK) {
        float fLIZIZ;
        View.OnClickListener onClickListener;
        String strLIZ;
        Map<String, String> mapLIZIZ;
        LiveRoomParams liveRoomParams;
        String enterFromMerge;
        String enterMethod;
        C1GMA c1gmaLIZIZ;
        Map<String, String> mapLIZIZ2;
        String str;
        TextView textView = this.LIZ;
        textView.setText(c2347031GnK.LIZJ());
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String strLIZ2 = c2347031GnK.LIZ();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZ2);
        if (numLIZIZ != null) {
            textView.setTextColor(numLIZIZ.intValue());
        }
        if (c2347031GnK.LIZIZ() > 0) {
            fLIZIZ = c2347031GnK.LIZIZ();
        } else {
            fLIZIZ = 13.0f;
        }
        textView.setTextSize(1, fLIZIZ);
        textView.setVisibility(0);
        this.LIZ.setTag(c2347031GnK);
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        if (StringUtilKt.isNotNullOrEmpty(c2347031GnK.LIZLLL())) {
            onClickListener = this.LIZLLL;
        } else {
            onClickListener = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
        String str2 = "";
        if (this.LJ == 2) {
            C622090OLk c622090OLk = this.LJI;
            if (c622090OLk != null) {
                liveRoomParams = (LiveRoomParams) c622090OLk.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            } else {
                liveRoomParams = null;
            }
            C622230OLy c622230OLy = new C622230OLy("livesdk_show_store_entrance", BaseParamsKt.orEmpty(this.LJI));
            c622230OLy.LIZJ("store_type", "shop");
            if (liveRoomParams != null) {
                enterFromMerge = liveRoomParams.getEnterFromMerge();
            } else {
                enterFromMerge = null;
            }
            c622230OLy.LIZJ("store_source_page", enterFromMerge);
            if (liveRoomParams != null) {
                enterMethod = liveRoomParams.getEnterMethod();
            } else {
                enterMethod = null;
            }
            c622230OLy.LIZJ("store_source_method", enterMethod);
            c622230OLy.LIZJ("store_group_type", "live");
            C2347021GnJ c2347021GnJ = this.LIZIZ;
            if (c2347021GnJ != null && (c1gmaLIZIZ = c2347021GnJ.LIZIZ()) != null && (mapLIZIZ2 = c1gmaLIZIZ.LIZIZ()) != null && (str = mapLIZIZ2.get("author_id")) != null) {
                str2 = str;
            }
            c622230OLy.LIZJ("author_id", str2);
            c622230OLy.LIZJ("live_anchor_id", this.LJFF);
            c622230OLy.LIZJ("entrance_location", "live_brand_speical");
            c622230OLy.LJII(null);
            return;
        }
        C1GMA c1gmaLIZIZ2 = this.LIZIZ.LIZIZ();
        if (c1gmaLIZIZ2 == null || (strLIZ = c1gmaLIZIZ2.LIZ()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("show");
        C622230OLy c622230OLy2 = new C622230OLy(StringBuilderCache.release(sb), BaseParamsKt.orEmpty(this.LJI));
        C1GMA c1gmaLIZIZ3 = this.LIZIZ.LIZIZ();
        if (c1gmaLIZIZ3 != null) {
            mapLIZIZ = c1gmaLIZIZ3.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        c622230OLy2.LIZLLL(mapLIZIZ);
        c622230OLy2.LIZLLL(this.LIZJ);
        String strLIZJ = c2347031GnK.LIZJ();
        if (strLIZJ != null) {
            str2 = strLIZJ;
        }
        c622230OLy2.LIZJ("button_text", str2);
        c622230OLy2.LJII(null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelper$switchAction$1] */
    public C2346981GnF(TextView tvTitle, C2347021GnJ marketComponent, Map map, C2346971GnE clickListener, int i, String roomId, C622090OLk c622090OLk) {
        Intrinsics.checkNotNullParameter(tvTitle, "tvTitle");
        Intrinsics.checkNotNullParameter(marketComponent, "marketComponent");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = tvTitle;
        this.LIZIZ = marketComponent;
        this.LIZJ = map;
        this.LIZLLL = clickListener;
        this.LJ = i;
        this.LJFF = roomId;
        this.LJI = c622090OLk;
        this.LJIIIIZZ = new Runnable() { // from class: com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelper$switchAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C2347031GnK> listLIZLLL = this.a.LIZIZ.LIZLLL();
                if (listLIZLLL == null) {
                    return;
                }
                C2346981GnF c2346981GnF = this.a;
                int i2 = c2346981GnF.LJII + 1;
                c2346981GnF.LJII = i2;
                if (i2 >= listLIZLLL.size()) {
                    this.a.LJII = 0;
                }
                if (!ViewCompat.isAttachedToWindow(this.a.LIZ)) {
                    return;
                }
                ViewPropertyAnimator duration = this.a.LIZ.animate().alpha(0.0f).setDuration(300L);
                AnimatorUtilsKt.doOnEnd(duration, new ALambdaS523S0200000_51(this.a, (C2346981GnF) listLIZLLL, (List<C2347031GnK>) 4));
                duration.start();
            }
        };
    }
}
