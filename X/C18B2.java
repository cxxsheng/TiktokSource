package X;

import com.bytedance.android.livesdk.dispatch.instance.generated.AnchorAnnouncementProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.AnchorPerfWidgetInstanceProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.DislikeProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.StableModeContextProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.StatusPanelProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.SubscribeAnchorProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.TestProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.UserProxy;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.18B2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C18B2 extends C1627510sLS {
    public boolean e;
    public final Map<String, AbstractC1154104Wq> b = new LinkedHashMap();
    public final Map<String, AbstractC1154104Wq> c = new LinkedHashMap();
    public final Map<String, Long> d = new LinkedHashMap();
    public final Disposable f = Yk1().subscribe(new Action() { // from class: X.04Wp
        @Override // io.reactivex.functions.Action
        public final void run() {
            DispatchLogUtil.LIZ("release all proxy");
            Iterator it = ((LinkedHashMap) this.a.b).values().iterator();
            while (it.hasNext()) {
                ((AbstractC1154104Wq) it.next()).LIZJ();
            }
            Disposable disposable = this.a.f;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    });

    public final void Zk1() {
        C18B3 c18b3 = new C18B3();
        c18b3.LIZIZ.put("Dislike", new DislikeProxy());
        c18b3.LIZIZ.put("SubscribeAnchor", new SubscribeAnchorProxy());
        c18b3.LIZIZ.put("User", new UserProxy());
        c18b3.LIZIZ.put("AnchorStatusCenter", new StatusPanelProxy());
        Map<String, AbstractC1154104Wq> map = c18b3.LIZIZ;
        Map<String, AbstractC1154104Wq> map2 = this.b;
        c18b3.LIZ.put("AnchorPerfWidget", new AnchorPerfWidgetInstanceProxy());
        c18b3.LIZ.put("Test", new TestProxy());
        c18b3.LIZ.put("AnchorAnnouncement", new AnchorAnnouncementProxy());
        c18b3.LIZIZ.put("StableMode", new StableModeContextProxy());
        map2.putAll(c18b3.LIZ);
        this.b.putAll(map);
        this.c.putAll(map);
        this.e = true;
    }
}
