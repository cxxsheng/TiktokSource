package Y;

import X.AbstractC21365618cd;
import X.C0X7D;
import X.C1006503ps;
import X.C16EO;
import X.C21505418zB;
import X.C21505518zC;
import X.C21506318zK;
import X.C21606819aR;
import X.C21615119bm;
import X.InterfaceC21363318cG;
import X.InterfaceC21510018zv;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.FeedAvatarView;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ARunnableS93S0300000_44 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS93S0300000_44 aRunnableS93S0300000_44) {
        ((ButtonAdBottomLabelView) aRunnableS93S0300000_44.l0).LIZIZ((View) aRunnableS93S0300000_44.l1, (Runnable) aRunnableS93S0300000_44.l2);
    }

    public static final void run$5(ARunnableS93S0300000_44 aRunnableS93S0300000_44) {
        Boolean bool;
        C21606819aR c21606819aR = (C21606819aR) aRunnableS93S0300000_44.l0;
        Aweme aweme = (Aweme) aRunnableS93S0300000_44.l1;
        Map<String, Object> map = (Map) aRunnableS93S0300000_44.l2;
        c21606819aR.h.bl1(5, "video_digg");
        c21606819aR.LJJII(true, aweme, map, false);
        DiggAnimationView diggAnimationView = c21606819aR.r;
        if (diggAnimationView != null && (bool = (Boolean) diggAnimationView.getTag(R.id.x_a_res_0x7f0a9eaa)) != null && bool.booleanValue()) {
            C1006503ps.LIZ(c21606819aR.r);
        } else {
            c21606819aR.r.LJIIIIZZ();
        }
    }

    public static final void run$7(ARunnableS93S0300000_44 aRunnableS93S0300000_44) {
        TextView textView = (TextView) aRunnableS93S0300000_44.l0;
        C21505418zB this$0 = (C21505418zB) aRunnableS93S0300000_44.l1;
        C21505518zC largePictureElement = (C21505518zC) aRunnableS93S0300000_44.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(largePictureElement, "$largePictureElement");
        String str = largePictureElement.LIZJ;
        this$0.getClass();
        textView.setTextColor(C21505418zB.LIZIZ(str, "#1F2129"));
    }

    public static final void run$0(ARunnableS93S0300000_44 aRunnableS93S0300000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS93S0300000_44.l0;
        ComponentRelation componentRelation = (ComponentRelation) aRunnableS93S0300000_44.l1;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS93S0300000_44.l2;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentRelation, "$componentRelation");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = componentRelation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "right_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.RIGHT_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        component.destroy();
    }

    public static final void run$1(ARunnableS93S0300000_44 aRunnableS93S0300000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS93S0300000_44.l0;
        ComponentRelation componentRelation = (ComponentRelation) aRunnableS93S0300000_44.l1;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS93S0300000_44.l2;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentRelation, "$componentRelation");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = componentRelation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_ion");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.ALPHA_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        component.destroy();
    }

    public static final void run$2(ARunnableS93S0300000_44 aRunnableS93S0300000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS93S0300000_44.l0;
        ComponentRelation componentRelation = (ComponentRelation) aRunnableS93S0300000_44.l1;
        InterfaceC21510018zv component = (InterfaceC21510018zv) aRunnableS93S0300000_44.l2;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentRelation, "$componentRelation");
        Intrinsics.checkNotNullParameter(component, "$component");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = componentRelation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_ion");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.ALPHA_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
        component.destroy();
    }

    public static final void run$4(ARunnableS93S0300000_44 aRunnableS93S0300000_44) {
        FeedAvatarView feedAvatarView = (FeedAvatarView) aRunnableS93S0300000_44.l0;
        FollowStatus followStatus = (FollowStatus) aRunnableS93S0300000_44.l1;
        Aweme aweme = (Aweme) aRunnableS93S0300000_44.l2;
        feedAvatarView.getClass();
        if (!TextUtils.isEmpty(followStatus.getUserId()) && TextUtils.equals(C16EO.LIZJ(aweme), followStatus.getUserId())) {
            if (aweme.getAuthor() != null) {
                aweme.getAuthor().setFollowStatus(followStatus.getFollowStatus());
            }
            HashMap map = new HashMap();
            map.put("aweme_state", feedAvatarView.d);
            C21615119bm c21615119bm = feedAvatarView.F;
            if (c21615119bm != null) {
                map.put("ad_state", c21615119bm);
            }
            map.put("event_type_state", feedAvatarView.e);
            feedAvatarView.LJJIIZI(followStatus.getFollowStatus(), map);
        }
    }

    public static final void run$6(ARunnableS93S0300000_44 aRunnableS93S0300000_44) {
        View targetView = (View) aRunnableS93S0300000_44.l0;
        Rect rect = (Rect) aRunnableS93S0300000_44.l1;
        AbstractC21365618cd this$0 = (AbstractC21365618cd) aRunnableS93S0300000_44.l2;
        Intrinsics.checkNotNullParameter(targetView, "$targetView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(targetView, iArr);
        if (iArr[0] > 0 && iArr[1] > 0) {
            if (rect == null) {
                float f = iArr[0];
                RectF rectF = new RectF(f, iArr[1], targetView.getWidth() + f, iArr[1] + targetView.getHeight());
                InterfaceC21363318cG interfaceC21363318cG = this$0.g;
                if (interfaceC21363318cG != null) {
                    interfaceC21363318cG.LIZJ(rectF);
                    return;
                }
                return;
            }
            RectF rectF2 = new RectF(iArr[0] - C0X7D.LIZLLL(rect.left, this$0), iArr[1] - C0X7D.LIZLLL(rect.top, this$0), iArr[0] + targetView.getWidth() + C0X7D.LIZLLL(rect.right, this$0), iArr[1] + targetView.getHeight() + C0X7D.LIZLLL(rect.bottom, this$0));
            InterfaceC21363318cG interfaceC21363318cG2 = this$0.g;
            if (interfaceC21363318cG2 == null) {
                return;
            }
            interfaceC21363318cG2.LIZJ(rectF2);
        }
    }

    public ARunnableS93S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
