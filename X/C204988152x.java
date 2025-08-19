package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckycat.service.tiger.ProxySchemaService;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.util.SchemaUtils;
import com.bytedance.ug.sdk.luckydog.api.window.DialogProperty;
import com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.152x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204988152x implements IDialogRequest {
    public static final Map<String, DialogProperty> LJII = new HashMap();
    public final Class<? extends AbstractActivityC205003153m> LIZ;
    public final Bundle LIZJ;
    public String LJ;
    public final DialogProperty LJI;
    public final Set<Integer> LIZIZ = new CopyOnWriteArraySet();
    public volatile int LJFF = 1;
    public final long LIZLLL = SystemClock.elapsedRealtime();

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final DialogProperty getProperty() {
        return this.LJI;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final String getSchema() {
        return LJ();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final String LIZ() {
        Bundle bundle = this.LIZJ;
        if (bundle == null) {
            return "";
        }
        return bundle.getString("popup_key", "");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final long LIZIZ() {
        Bundle bundle = this.LIZJ;
        if (bundle == null) {
            return -1L;
        }
        return bundle.getLong("popup_id", 0L);
    }

    public final String LIZJ() {
        return this.LIZJ.getString("enter_from");
    }

    public final int LIZLLL() {
        return this.LIZJ.getInt("is_force");
    }

    public final String LJFF() {
        Bundle bundle = this.LIZJ;
        if (bundle == null) {
            return "";
        }
        return bundle.getString(MiPushMessage.KEY_TITLE, "");
    }

    public final boolean LJII() {
        if (this.LIZJ.getInt("popup_type", 0) != 3) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final String getNewScene() {
        return this.LIZJ.getString(Scene.SCENE_SERVICE, "");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final boolean getTinyEnqueue() {
        return this.LIZJ.getBoolean("tiny_enqueue", false);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final boolean isTiny() {
        return this.LIZJ.getBoolean("is_tiny", false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogRequest{mActivityClass=");
        sb.append(this.LIZ);
        sb.append(", mData=");
        sb.append(this.LIZJ);
        sb.append(", mEnqueueTime=");
        sb.append(this.LIZLLL);
        sb.append(", mProperty=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final String LJ() {
        String string = this.LIZJ.getString("key_lynx_schema", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLynxSchema, before map schema = ");
        sb.append(string);
        LuckyDogLogger.i("DialogRequest", StringBuilderCache.release(sb));
        if (LuckyDogSDKApiManager.getInstance().getEnableContainer()) {
            ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
            if (SchemaUtils.isProxySchema(string) && iLuckyDogContainerService != null) {
                String redirectSchema = iLuckyDogContainerService.getRedirectSchema(string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getLynxSchema, after dog container map schema = ");
                sb2.append(redirectSchema);
                LuckyDogLogger.i("DialogRequest", StringBuilderCache.release(sb2));
                return redirectSchema;
            }
        }
        ProxySchemaService proxySchemaService = (ProxySchemaService) UgServiceMgr.get(ProxySchemaService.class);
        if (proxySchemaService != null) {
            String map = proxySchemaService.map(string);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getLynxSchema, after cat container map schema = ");
            sb3.append(map);
            LuckyDogLogger.i("DialogRequest", StringBuilderCache.release(sb3));
            return map;
        }
        return string;
    }

    public final String LJI() {
        int size = ((CopyOnWriteArraySet) this.LIZIZ).size();
        Iterator it = ((CopyOnWriteArraySet) this.LIZIZ).iterator();
        String strRelease = "";
        while (it.hasNext()) {
            size--;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(((Integer) it.next()).toString());
            strRelease = StringBuilderCache.release(sb);
            if (size > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        return strRelease;
    }

    public final void LJIIIIZZ(String str) {
        boolean z;
        this.LJ = str;
        if (!TextUtils.isEmpty(str) && !"has_shown".equals(str)) {
            long jLIZIZ = LIZIZ();
            String strLJFF = LJFF();
            String strLIZ = LIZ();
            String strLIZJ = LIZJ();
            if (LIZLLL() == 1) {
                z = true;
            } else {
                z = false;
            }
            C204938150z.LJIIIZ(jLIZIZ, strLJFF, strLIZ, strLIZJ, str, z);
        }
    }

    public final void LJIIIZ(int i) {
        if (((CopyOnWriteArraySet) this.LIZIZ).contains(Integer.valueOf(i))) {
            ((CopyOnWriteArraySet) this.LIZIZ).remove(Integer.valueOf(i));
        }
        ((CopyOnWriteArraySet) this.LIZIZ).add(Integer.valueOf(i));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest
    public final void show(final IDialogCallback iDialogCallback) {
        Map<String, Object> map = C204989152y.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialog: dialog= ");
        sb.append(this);
        LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb));
        C204989152y.LJII.postDelayed(new Runnable(this, iDialogCallback) { // from class: X.1530
            public CallbackRunnable _d_p;
            public final C204988152x a;
            public final IDialogCallback b;

            /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 872
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1530.run():void");
            }

            {
                this.a = this;
                this.b = iDialogCallback;
            }
        }, 100L);
    }

    public C204988152x(Class<? extends AbstractActivityC205003153m> cls, Bundle bundle) {
        DialogProperty.Type type;
        this.LIZ = cls;
        this.LIZJ = bundle;
        String string = bundle.getString("key_priority", "");
        HashMap map = (HashMap) LJII;
        if (map.containsKey(cls.getCanonicalName())) {
            this.LJI = (DialogProperty) map.get(cls.getCanonicalName());
            return;
        }
        if (!TextUtils.isEmpty(string)) {
            for (DialogProperty.Priority priority : DialogProperty.Priority.values()) {
                if (priority.name().equalsIgnoreCase(string)) {
                    if ("com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog".equals(cls.getCanonicalName())) {
                        type = DialogProperty.Type.DIALOG_FLEXIBLE;
                    } else {
                        type = DialogProperty.Type.UNKNOWN;
                    }
                    this.LJI = new DialogProperty(priority, type);
                    return;
                }
            }
        }
        this.LJI = new DialogProperty(DialogProperty.Priority.Default, DialogProperty.Type.UNKNOWN);
    }
}
