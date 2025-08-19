package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0h9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197310h9a extends RequestParamsModule implements InterfaceC1197320h9b {
    @Override // X.InterfaceC1197320h9b
    @Deprecated(message = "仅 AI 搜老框架使用")
    public final void LL() {
        FragmentActivity fragmentActivity;
        AiContextViewModel aiContextViewModelLIZ;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1200350hEU) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1200350hEU) {
                obj = next;
            }
            InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) obj;
            if (interfaceC1200350hEU != null) {
                interfaceC1200350hEU.cancelAll();
            }
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (aiContextViewModelLIZ = C1197220h9R.LIZ(fragmentActivity)) != null) {
            aiContextViewModelLIZ.Zk1();
            aiContextViewModelLIZ.a = true;
        }
        C1203760hJz.LIZIZ();
    }

    public C1197310h9a(RequestParamsConfig requestParamsConfig) {
        super(requestParamsConfig);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H c0z4h;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("SearchAiSseNetwork");
        if ((iModuleLIZ instanceof C0Z4H) && (c0z4h = (C0Z4H) iModuleLIZ) != null) {
            c0z4h.LJLJJL(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule, X.C0Z4L
    public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
        String str;
        EnterMobParams enterMobParams;
        String enterMethod;
        String str2;
        FragmentActivity fragmentActivity;
        C1200530hEm c1200530hEmLIZ;
        C1202560hI3 c1202560hI3Yk1;
        C1202540hI1 c1202540hI1;
        FragmentActivity fragmentActivity2;
        C1200530hEm c1200530hEmLIZ2;
        C1202560hI3 c1202560hI3Yk12;
        Type type;
        UrlModel urlModel;
        String uri;
        String str3;
        String str4;
        Fragment fragment;
        C0Z4V c0z4vLIZ;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(params, "params");
        int iLIZ = C0Z0R.LIZ(params);
        Object obj = params.get("search_source");
        AiCardClientDataHolder aiCardClientDataHolderLJLIL = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragmentActivity2 = c0zhlB0.LIZJ) != null && (c1200530hEmLIZ2 = C895680YyB.LIZ(fragmentActivity2)) != null && (c1202560hI3Yk12 = c1200530hEmLIZ2.Yk1()) != null) {
                enterMobParams = c1202560hI3Yk12.LIZ;
            } else {
                enterMobParams = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search_source is null: keyword:");
            sb.append(params.get("keyword"));
            sb.append("，enterMethod: ");
            if (enterMobParams != null) {
                enterMethod = enterMobParams.getEnterMethod();
            } else {
                enterMethod = null;
            }
            sb.append(enterMethod);
            sb.append(", enterKeyword: ");
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (c1200530hEmLIZ = C895680YyB.LIZ(fragmentActivity)) != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (c1202540hI1 = c1202560hI3Yk1.LIZIZ) != null) {
                str2 = c1202540hI1.LIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
            SearchTool.LIZJ("search_source is null");
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null && (fragment = c0zhlB03.LIZIZ) != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
            aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iLIZ);
        }
        String str5 = "";
        if (aiCardClientDataHolderLJLIL != null) {
            AiStatusRecordInfo aiStatusRecordInfoLJII = aiCardClientDataHolderLJLIL.LJII();
            if (aiStatusRecordInfoLJII != null) {
                if (str == null) {
                    str = "";
                }
                aiStatusRecordInfoLJII.setSearch_source(str);
            }
            C1197360h9f c1197360h9f = aiCardClientDataHolderLJLIL.b;
            if (c1197360h9f != null && c1197360h9f.LJIILL != null) {
                String str6 = aiCardClientDataHolderLJLIL.c;
                if (str6 == null) {
                    str6 = "";
                }
                params.put("original_search_id", str6);
                String str7 = aiCardClientDataHolderLJLIL.b.LJIILL;
                if (str7 == null) {
                    str7 = "";
                }
                params.put("original_query", str7);
            }
            C1197360h9f c1197360h9f2 = aiCardClientDataHolderLJLIL.b;
            if (c1197360h9f2 != null && (type = c1197360h9f2.LIZIZ) != null) {
                int i = C1197290h9Y.LIZ[type.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C1197370h9g c1197370h9g = aiCardClientDataHolderLJLIL.b.LJFF;
                            if (c1197370h9g == null || (str4 = c1197370h9g.LIZ) == null || StringsKt__StringsKt.isBlank(str4)) {
                                SearchTool.LIZJ("videoId is null");
                            }
                            C1197370h9g c1197370h9g2 = aiCardClientDataHolderLJLIL.b.LJFF;
                            if (c1197370h9g2 != null && (str3 = c1197370h9g2.LIZ) != null) {
                                str5 = str3;
                            }
                            params.put("ai_search_enter_from_group_id", str5);
                            return;
                        }
                        return;
                    }
                    C1200360hEV c1200360hEV = aiCardClientDataHolderLJLIL.b.LJ;
                    if (c1200360hEV != null && (urlModel = c1200360hEV.LIZIZ) != null && (uri = urlModel.getUri()) != null && !StringsKt__StringsKt.isBlank(uri)) {
                        return;
                    }
                    SearchTool.LIZJ("image_uri is null");
                    return;
                }
                params.put("is_asr_input", ProfileManager.VERSION);
            }
        }
    }
}
