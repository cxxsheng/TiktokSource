package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImBulletRevertSettings;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730500v1Z extends C577040MdP<ImBulletViewContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    @Override // X.C577040MdP, X.C0MXR
    public final Object LIZLLL() {
        return super.LIZLLL();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIIL */
    public final BaseContent LIZLLL() {
        return super.LIZLLL();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final ImBulletViewContent LJ() {
        ImBulletViewContent.AbParams abParams;
        String abKey;
        Map<String, ImBulletViewContent> abContentMap;
        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) super.LJ();
        String asString = null;
        if (imBulletViewContent != null && (abParams = imBulletViewContent.getAbParams()) != null && (abKey = abParams.getAbKey()) != null && abKey.length() != 0 && (abContentMap = abParams.getAbContentMap()) != null && !abContentMap.isEmpty()) {
            try {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) ConfigCenter.getInstance().getValueByKey(abParams.getAbKey(), false);
                if (jsonPrimitive != null) {
                    asString = jsonPrimitive.getAsString();
                }
                Map<String, ImBulletViewContent> abContentMap2 = abParams.getAbContentMap();
                Intrinsics.checkNotNull(abContentMap2);
                ImBulletViewContent imBulletViewContent2 = abContentMap2.get(asString);
                if (imBulletViewContent2 != null) {
                    return imBulletViewContent2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.bul51", "pacon2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
            }
        }
        return imBulletViewContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1730500v1Z(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (((Boolean) ImBulletRevertSettings.LIZ.getValue()).booleanValue()) {
            return new C579260Mgz(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        UrlModel coverUrl;
        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) baseContent;
        if (!C1732790v5G.LJIIIIZZ(this.LIZ) || imBulletViewContent == null || (coverUrl = imBulletViewContent.getCoverUrl()) == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(coverUrl, null, Integer.valueOf((int) UExKt.dp(168)), Integer.valueOf((int) UExKt.dp(224)), null, false, false, null, null, false, null, null, 8178));
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 110 && !eachMsg.isRecalled()) {
            ImBulletViewContent imBulletViewContent = (ImBulletViewContent) CommonExtKt.LJJJZ(eachMsg, ImBulletViewContent.class, true);
            boolean zLJJJJZ = CommonExtKt.LJJJJZ(imBulletViewContent);
            if (!zLJJJJZ) {
                IBulletService iBulletServiceLJIILIIL = IMBulletService.LJIILIIL();
                String strValueOf = String.valueOf(eachMsg.getMsgId());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bullet not supported this Message to Show, with message id(");
                sb.append(eachMsg.getMsgId());
                sb.append("), sender(");
                sb.append(eachMsg.getSender());
                sb.append("), type(");
                if (imBulletViewContent != null) {
                    numValueOf = Integer.valueOf(imBulletViewContent.getType());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(") content(");
                sb.append(imBulletViewContent);
                sb.append(')');
                iBulletServiceLJIILIIL.LJI(strValueOf, "", "resolve", "resolve", StringBuilderCache.release(sb));
            }
            return zLJJJJZ;
        }
        return false;
    }
}
