package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.070f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C18342070f extends C04YA {
    public View c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public C18343070g g;
    public User h;
    public String j;
    public String k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1234m;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/LiveProfileAnonymousFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveProfileAnonymousFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a213";
    }

    public final void uV(User user) {
        C18343070g c18343070g;
        this.h = user;
        if (user.adversaryUserStatus == 3 && (c18343070g = this.g) != null) {
            List<ImageModel> badgeImageListV2 = user.getBadgeImageListV2();
            ArrayList arrayList = new ArrayList();
            if (badgeImageListV2 != null && badgeImageListV2.size() > 0) {
                for (int i = 0; i < badgeImageListV2.size(); i++) {
                    if (badgeImageListV2.get(i).getImageType() == 1) {
                        arrayList.add(badgeImageListV2.get(i));
                    }
                }
            }
            c18343070g.setData(arrayList);
            return;
        }
        UIUtils.setViewVisibility(this.f, 8);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bd1, viewGroup, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && !this.f1234m) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08632b));
        }
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.user_name);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._30v_res_0x7f0ac298);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._324_res_0x7f0ac2f1);
        this.d.setText(this.j);
        if (!TextUtils.isEmpty(this.k)) {
            this.e.setText(this.k);
        }
        this.g = new C18343070g();
        this.f.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f.setAdapter(this.g);
        uV(this.h);
        long jUptimeMillis = SystemClock.uptimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.liv715", "ocv", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C936910aNa.LJIIJ("ttlive_profile_first_screen", 0, jUptimeMillis - this.l, jSONObject);
        return this.c;
    }
}
