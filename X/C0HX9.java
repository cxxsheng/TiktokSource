package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HX9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HX9 implements C0HWY {
    public final Context LIZ;
    public final Map<String, InterfaceC447020HYb> LIZIZ = new ConcurrentHashMap();

    public C0HX9(final Context context) {
        this.LIZ = context;
        ProcessEnum processEnumLJII = ToolUtils.LJII(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityWakeupService init on ");
        sb.append(processEnumLJII.processSuffix);
        sb.append(" process");
        C0HTH.LIZ("ActivityWakeupService", StringBuilderCache.release(sb));
        if (processEnumLJII == ProcessEnum.MAIN) {
            CrossProcessHelper crossProcessHelper = CrossProcessHelper.getInstance();
            if (C0HXA.f == null) {
                synchronized (C0HXA.class) {
                    if (C0HXA.f == null) {
                        C0HXA.f = new C0HXA();
                    }
                }
            }
            crossProcessHelper.registerMethodObserver(C0HXA.f);
            CrossProcessHelper.getInstance().registerMethodObserver(new IMethodObserver(context) { // from class: X.0HXy
                public final Context a;
                public final ProcessEnum b;

                @Override // com.bytedance.common.process.cross.IMethodObserver
                public final String getMethodName() {
                    return "hookStartActivity";
                }

                {
                    this.a = context;
                    this.b = ToolUtils.LJII(context);
                }

                @Override // com.bytedance.common.process.cross.IMethodObserver
                public final String onMethodCall(ProcessEnum processEnum, List list) {
                    if (this.b == ProcessEnum.MAIN) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("hookStartActivity called from ");
                        sb2.append(processEnum.processSuffix);
                        sb2.append(" process , try init ActivityWakeUpHelper");
                        C0HTH.LIZ("AllianceCrossProcessHookStartActivityMethod", StringBuilderCache.release(sb2));
                        C446750HXa.LIZJ().LJFF(this.a, true);
                        return null;
                    }
                    return null;
                }
            });
        }
        if (processEnumLJII != ProcessEnum.SMP && PushServiceManager.get().getPushExternalService().curIsWorkerProcess(context)) {
            CrossProcessHelper.getInstance().registerMethodObserver(new IMethodObserver(context) { // from class: X.0HXT
                public final Context a;
                public final ProcessEnum b;

                @Override // com.bytedance.common.process.cross.IMethodObserver
                public final String getMethodName() {
                    return "startActivityCallback";
                }

                {
                    this.a = context;
                    this.b = ToolUtils.LJII(context);
                }

                @Override // com.bytedance.common.process.cross.IMethodObserver
                public final String onMethodCall(ProcessEnum processEnum, List list) {
                    InterfaceC447020HYb interfaceC447020HYb;
                    if (list != null && PushServiceManager.get().getPushExternalService().curIsWorkerProcess(this.a)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start activity callback on  ");
                        sb2.append(this.b);
                        sb2.append(" process");
                        C0HTH.LIZ("AllianceCrossProcessStartActivityCallbackMethod", StringBuilderCache.release(sb2));
                        String str = (String) list.get(0);
                        String str2 = (String) list.get(1);
                        String str3 = (String) list.get(2);
                        C0HWY c0hwyLIZIZ = C443700HLh.LIZ.LIZIZ();
                        boolean zEquals = TextUtils.equals(str2, ProfileManager.VERSION);
                        C0HX9 c0hx9 = (C0HX9) c0hwyLIZIZ;
                        c0hx9.getClass();
                        if (!TextUtils.isEmpty(str) && (interfaceC447020HYb = (InterfaceC447020HYb) ((ConcurrentHashMap) c0hx9.LIZIZ).get(str)) != null) {
                            interfaceC447020HYb.LIZ(str3, zEquals);
                            ((ConcurrentHashMap) c0hx9.LIZIZ).remove(str);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            });
        }
    }

    public final void LIZ(String str, InterfaceC447020HYb interfaceC447020HYb) {
        if (TextUtils.isEmpty(str)) {
            interfaceC447020HYb.LIZ("uri is empty", false);
        }
        String strValueOf = String.valueOf(ToolUtils.LJFF());
        ((ConcurrentHashMap) this.LIZIZ).put(strValueOf, interfaceC447020HYb);
        ArrayList arrayList = new ArrayList();
        arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        arrayList.add(strValueOf);
        arrayList.add(str);
        arrayList.add(String.valueOf(((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.LIZ).LLLLLZIL()));
        CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "startActivity", arrayList);
    }
}
