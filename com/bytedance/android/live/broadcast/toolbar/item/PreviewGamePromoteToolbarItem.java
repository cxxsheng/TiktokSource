package com.bytedance.android.live.broadcast.toolbar.item;

import X.C04PZ;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.viewmodel.PreviewGamePromoteViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class PreviewGamePromoteToolbarItem extends PreviewSimpleToolbarItem {
    public final Context L;
    public final PreviewWidgetContext M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f5645O;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LIZLLL() {
        LJJIIZ();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJIJJ() {
        super.LJIJJ();
        LJIIIZ();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJIJI() {
        super.LJIJI();
        LJIIJ("已添加", false);
    }

    public final PreviewGamePromoteViewModel LJJIIJZLJL() {
        return (PreviewGamePromoteViewModel) this.N.getValue();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIJJLI() {
        String str;
        Pair[] pairArr = new Pair[1];
        PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL = LJJIIJZLJL();
        if (previewGamePromoteViewModelLJJIIJZLJL != null && previewGamePromoteViewModelLJJIIJZLJL.h) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("open_promotion_page", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(MapsKt__MapsKt.emptyMap());
        return mapMutableMapOf;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJI() throws JSONException {
        super.LJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game icon show: ");
        sb.append(this.h.q);
        ALogger.d("PreviewGamePromoteViewModel", StringBuilderCache.release(sb));
        if (LJJIIJZLJL() != null) {
            PreviewGamePromoteViewModel.el1("label_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, this.h.q)), null);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        boolean z;
        String strCl1;
        String str;
        String str2;
        String str3;
        String strCl12;
        String str4;
        super.LJJIFFI();
        PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL = LJJIIJZLJL();
        if (previewGamePromoteViewModelLJJIIJZLJL != null && previewGamePromoteViewModelLJJIIJZLJL.h) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
            idString.toString();
            linkedHashMap.put("anchor_id", idString);
            int i = C04PZ.LIZ[this.M.gl1().getValue().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str3 = "others";
                        } else {
                            str3 = "third_party";
                        }
                    } else {
                        str3 = "game";
                    }
                } else {
                    str3 = "video_live";
                }
            } else {
                str3 = "voice_live";
            }
            linkedHashMap.put("live_type", str3);
            PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL2 = LJJIIJZLJL();
            if (previewGamePromoteViewModelLJJIIJZLJL2 != null) {
                strCl12 = previewGamePromoteViewModelLJJIIJZLJL2.cl1((StartLiveViewModel) this.f5645O.getValue(), this.M.gl1().getValue());
            } else {
                strCl12 = null;
            }
            linkedHashMap.put("promotion_page_uri", String.valueOf(strCl12));
            PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL3 = LJJIIJZLJL();
            if (previewGamePromoteViewModelLJJIIJZLJL3 != null) {
                str4 = previewGamePromoteViewModelLJJIIJZLJL3.j;
            } else {
                str4 = null;
            }
            linkedHashMap.put("container_type", String.valueOf(str4));
            IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iHostGameCP != null) {
                iHostGameCP.LLLLLLIL(this.L, linkedHashMap);
            }
            PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL4 = LJJIIJZLJL();
            if (previewGamePromoteViewModelLJJIIJZLJL4 != null) {
                previewGamePromoteViewModelLJJIIJZLJL4.gl1();
            }
            PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL5 = LJJIIJZLJL();
            if (previewGamePromoteViewModelLJJIIJZLJL5 != null) {
                previewGamePromoteViewModelLJJIIJZLJL5.h = false;
            }
        } else {
            ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
            Context context = this.L;
            PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL6 = LJJIIJZLJL();
            if (previewGamePromoteViewModelLJJIIJZLJL6 != null) {
                strCl1 = previewGamePromoteViewModelLJJIIJZLJL6.cl1((StartLiveViewModel) this.f5645O.getValue(), this.M.gl1().getValue());
            } else {
                strCl1 = null;
            }
            iLiveActionHandlerActionHandler.handle(context, strCl1);
            if (LJJIIJZLJL() != null) {
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, this.h.q));
                Pair[] pairArr = new Pair[2];
                PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL7 = LJJIIJZLJL();
                String str5 = "";
                if (previewGamePromoteViewModelLJJIIJZLJL7 == null || (str = previewGamePromoteViewModelLJJIIJZLJL7.j) == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("container_type", str);
                PreviewGamePromoteViewModel previewGamePromoteViewModelLJJIIJZLJL8 = LJJIIJZLJL();
                if (previewGamePromoteViewModelLJJIIJZLJL8 == null || (str2 = previewGamePromoteViewModelLJJIIJZLJL8.i) == null) {
                    str2 = "";
                }
                String path = Uri.parse(str2).getPath();
                if (path != null) {
                    str5 = path;
                }
                pairArr[1] = TuplesKt.to("url", str5);
                PreviewGamePromoteViewModel.el1("open_promotion_page", mapMapOf, MapsKt__MapsKt.mapOf(pairArr));
            }
        }
        if (LJJIIJZLJL() != null) {
            PreviewGamePromoteViewModel.el1("label_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, this.h.q)), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ() {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.item.PreviewGamePromoteToolbarItem.LJJIIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewGamePromoteToolbarItem(RoomCreateInfo.ConfigItem config, Context context, PreviewWidgetContext dataContext) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = context;
        this.M = dataContext;
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(175));
        this.f5645O = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(174));
        LJJIIZ();
    }
}
