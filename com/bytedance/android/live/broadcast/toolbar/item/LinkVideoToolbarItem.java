package com.bytedance.android.live.broadcast.toolbar.item;

import X.C1447680nfP;
import X.C289910BHu;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoManager;
import com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class LinkVideoToolbarItem extends PreviewSimpleToolbarItem {
    public final Context L;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class LinkState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ LinkState[] $VALUES;
            public static final LinkState FIRST_ENTER;
            public static final LinkState LINK_VIDEO;
            public static final LinkState UN_LINK_VIDEO;

            public static EnumEntries<LinkState> getEntries() {
                return $ENTRIES;
            }

            public static LinkState[] values() {
                return (LinkState[]) $VALUES.clone();
            }

            static {
                LinkState linkState = new LinkState("FIRST_ENTER", 0);
                FIRST_ENTER = linkState;
                LinkState linkState2 = new LinkState("UN_LINK_VIDEO", 1);
                UN_LINK_VIDEO = linkState2;
                LinkState linkState3 = new LinkState("LINK_VIDEO", 2);
                LINK_VIDEO = linkState3;
                LinkState[] linkStateArr = {linkState, linkState2, linkState3};
                $VALUES = linkStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(linkStateArr);
            }

            public static LinkState valueOf(String str) {
                return (LinkState) Enum.valueOf(LinkState.class, str);
            }

            public LinkState(String str, int i) {
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final boolean LJII() {
        return !LivePluginProperties.LIVE_LINK_VIDEO_DOT_CLICK.LIZ().booleanValue();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LJIIIIZZ() {
        ILinkVideoManager linkVideoManager;
        super.LJIIIIZZ();
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (linkVideoManager = iRoomModuleService.getLinkVideoManager()) != null) {
            linkVideoManager.removeLinkVideoListener();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        Companion.LinkState linkState;
        ILinkVideoManager linkVideoManager;
        IRoomModuleService iRoomModuleService;
        IUILinkVideoManager uILinkVideoManager;
        IRoomModuleService iRoomModuleService2;
        IUILinkVideoManager uILinkVideoManager2;
        Long lValueOf;
        IUILinkVideoManager uILinkVideoManager3;
        ILinkVideoManager linkVideoManager2;
        super.LJJIFFI();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_LINK_VIDEO_DOT_CLICK;
        if (Intrinsics.areEqual(pluginProperty.LIZ(), Boolean.FALSE)) {
            linkState = Companion.LinkState.FIRST_ENTER;
        } else {
            IRoomModuleService iRoomModuleService3 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService3 != null && (linkVideoManager = iRoomModuleService3.getLinkVideoManager()) != null && linkVideoManager.isVideoLinked()) {
                linkState = Companion.LinkState.LINK_VIDEO;
            } else {
                linkState = Companion.LinkState.UN_LINK_VIDEO;
            }
        }
        int i = C1447680nfP.LIZ[linkState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    String str = this.h.q;
                    if (this.L instanceof FragmentActivity) {
                        IRoomModuleService iRoomModuleService4 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                        if (iRoomModuleService4 != null && (linkVideoManager2 = iRoomModuleService4.getLinkVideoManager()) != null) {
                            lValueOf = Long.valueOf(linkVideoManager2.getLinkedVideoId());
                        } else {
                            lValueOf = null;
                        }
                        IRoomModuleService iRoomModuleService5 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                        if (iRoomModuleService5 != null && (uILinkVideoManager3 = iRoomModuleService5.getUILinkVideoManager()) != null) {
                            FragmentManager supportFragmentManager = ((FragmentActivity) this.L).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            uILinkVideoManager3.goItemVideoPreview(lValueOf, str, supportFragmentManager);
                        }
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                String str2 = this.h.q;
                if ((this.L instanceof FragmentActivity) && (iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (uILinkVideoManager2 = iRoomModuleService2.getUILinkVideoManager()) != null) {
                    FragmentManager supportFragmentManager2 = ((FragmentActivity) this.L).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                    uILinkVideoManager2.goLinkVideoDialog(str2, supportFragmentManager2);
                }
            }
        } else {
            String str3 = this.h.q;
            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                if ((this.L instanceof FragmentActivity) && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (uILinkVideoManager = iRoomModuleService.getUILinkVideoManager()) != null) {
                    FragmentManager supportFragmentManager3 = ((FragmentActivity) this.L).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
                    IUILinkVideoManager.DefaultImpls.goIntroduceDialog$default(uILinkVideoManager, supportFragmentManager3, str3, false, 4, null);
                }
            } else {
                ALogger.e("LinkVideoToolbarItem", "Introduce extra is null");
            }
        }
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        LJIILL(false, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkVideoToolbarItem(Context context, RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext) {
        ILinkVideoManager linkVideoManager;
        ILinkVideoManager linkVideoManager2;
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = context;
        ALogger.d("LinkVideoToolbarItem", "LinkVideoToolbarItem init");
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (linkVideoManager2 = iRoomModuleService.getLinkVideoManager()) != null && linkVideoManager2.isVideoLinked()) {
            LJIIJ("已关联", true);
        } else {
            LJIIJ("未关联", true);
        }
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null && (linkVideoManager = iRoomModuleService2.getLinkVideoManager()) != null) {
            linkVideoManager.addLinkVideoListener(new ILinkVideoManager.LinkVideoListener() { // from class: X.0nfQ
                @Override // com.bytedance.android.livesdk.linkvideo.ILinkVideoManager.LinkVideoListener
                public final void onLinkVideo(long j) {
                    if (j > 0) {
                        this.LIZ.LJIIJ("已关联", true);
                    } else {
                        this.LIZ.LJIIJ("未关联", true);
                    }
                }
            });
        }
    }
}
