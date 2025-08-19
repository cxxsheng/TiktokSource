package X;

import android.os.Bundle;
import com.bytedance.android.annie.api.param.AnnieViewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1538300q1Z {
    public int annieIsPreRender;
    public final Bundle bundle;
    public InterfaceC1538840q2R commonLifecycle;
    public String containerId;
    public volatile String monitorID;
    public String url;
    public final String uuid;
    public String type = "";
    public AnnieViewType viewType = AnnieViewType.CARD;
    public int annieIsCard = -1;

    public final int getAnnieIsCard() {
        return this.annieIsCard;
    }

    public final int getAnnieIsPreRender() {
        return this.annieIsPreRender;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final InterfaceC1538840q2R getCommonLifecycle() {
        return this.commonLifecycle;
    }

    public final String getContainerId() {
        return this.containerId;
    }

    public final String getMonitorID() {
        return this.monitorID;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final AnnieViewType getViewType() {
        return this.viewType;
    }

    private final String generateID() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('-');
        sb.append(UUID.randomUUID());
        return StringBuilderCache.release(sb);
    }

    public final String getBizKey() {
        try {
            Bundle bundle = this.bundle;
            if (bundle != null) {
                String string = bundle.getString("biz_key");
                if (string != null) {
                    return string;
                }
            }
            return "host";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.api.par1.bas179", "gbizk", "java/lang/Throwable", ProfileManager.VERSION);
            return "host";
        }
    }

    public final void setAnnieIsCard(int i) {
        this.annieIsCard = i;
    }

    public final void setAnnieIsPreRender(int i) {
        this.annieIsPreRender = i;
    }

    public final void setCommonLifecycle(InterfaceC1538840q2R interfaceC1538840q2R) {
        this.commonLifecycle = interfaceC1538840q2R;
    }

    public final void setMonitorID(String str) {
        this.monitorID = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setContainerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.containerId = str;
    }

    public final void setViewType(AnnieViewType annieViewType) {
        Intrinsics.checkNotNullParameter(annieViewType, "<set-?>");
        this.viewType = annieViewType;
    }

    public C1538300q1Z(InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle, String str) {
        this.commonLifecycle = interfaceC1538840q2R;
        this.bundle = bundle;
        String strGenerateID = generateID();
        this.containerId = strGenerateID;
        this.uuid = str == null ? strGenerateID : str;
    }
}
