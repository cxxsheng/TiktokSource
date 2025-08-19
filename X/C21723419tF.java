package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.resolver.ResolverType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: X.19tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21723419tF {
    public final HashMap<ResolverType, InterfaceC21723319tE> LIZ;

    public C21723419tF() {
        HashMap<ResolverType, InterfaceC21723319tE> map = new HashMap<>();
        this.LIZ = map;
        map.put(ResolverType.TYPE_APP_LINK, new C21723519tG());
        map.put(ResolverType.TYPE_DEEP_LINK, new C21723619tH());
    }

    public final void LIZIZ(Context context, Intent intent) {
        Uri data;
        C462740HyX.LIZJ("ResolverManager", "parse intent");
        if (intent != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        final C21728119u0 c21728119u0 = new C21728119u0();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_init", ZlinkApi.INSTANCE.isInited());
            jSONObject.put("uri", data.toString());
            C21727119tq.LIZJ("start to parse link", "link_invoke", jSONObject, c21728119u0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onLinkParseStart", "java/lang/Exception", ProfileManager.VERSION);
            if (data == null) {
                return;
            }
        }
        if (ZlinkApi.INSTANCE.isInited()) {
            LIZ(context, data, c21728119u0);
            return;
        }
        final Uri uri = Uri.parse(data.toString());
        final String canonicalName = context.getClass().getCanonicalName();
        ((CopyOnWriteArraySet) C21722019t1.LIZLLL).add(new InterfaceC21729719uG() { // from class: X.19tg
            @Override // X.InterfaceC21729719uG
            public final void LIZ() {
                ((CopyOnWriteArraySet) C21722019t1.LIZLLL).remove(this);
                if (C21722419t5.LIZIZ(canonicalName)) {
                    this.LIZLLL.LIZ(C21722719t8.LIZ(), uri, c21728119u0);
                }
            }
        });
    }

    public final void LIZ(Context context, Uri uri, C21728119u0 c21728119u0) {
        if (uri == null) {
            return;
        }
        Iterator<Map.Entry<ResolverType, InterfaceC21723319tE>> it = this.LIZ.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<ResolverType, InterfaceC21723319tE> next = it.next();
            String string = next.getKey().toString();
            InterfaceC21723319tE value = next.getValue();
            if (value.LIZ(uri)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resolver by ");
                sb.append(string);
                C462740HyX.LIZJ("ResolverManager", StringBuilderCache.release(sb));
                value.LIZIZ(uri, c21728119u0);
                break;
            }
        }
        InterfaceC21728619u5 interfaceC21728619u5 = (InterfaceC21728619u5) C21722819t9.LIZIZ(InterfaceC21728619u5.class);
        if (interfaceC21728619u5 != null) {
            interfaceC21728619u5.LIZLLL();
        }
    }
}
