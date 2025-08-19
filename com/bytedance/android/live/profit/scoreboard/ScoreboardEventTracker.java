package com.bytedance.android.live.profit.scoreboard;

import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1464930o7E;
import X.C17Y0;
import X.C20936016pX;
import X.C21089217Xz;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC21087517Xi;
import X.InterfaceC21088717Xu;
import X.InterfaceC21088917Xw;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScoreboardEventTracker implements C07VH {
    public final ILinkService a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC21088917Xw c;
    public final InterfaceC21088717Xu d;
    public final C17Y0 e;

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ToastContent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ToastContent[] $VALUES;
        public static final ToastContent InvitationDeclined;
        public static final ToastContent InvitationSent;
        public static final ToastContent RoundStarted;
        public final String value;

        public static EnumEntries<ToastContent> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ToastContent[] values() {
            return (ToastContent[]) $VALUES.clone();
        }

        static {
            ToastContent toastContent = new ToastContent("InvitationSent", 0, "waiting");
            InvitationSent = toastContent;
            ToastContent toastContent2 = new ToastContent("RoundStarted", 1, "start");
            RoundStarted = toastContent2;
            ToastContent toastContent3 = new ToastContent("InvitationDeclined", 2, "refuse");
            InvitationDeclined = toastContent3;
            ToastContent[] toastContentArr = {toastContent, toastContent2, toastContent3};
            $VALUES = toastContentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(toastContentArr);
        }

        public static ToastContent valueOf(String str) {
            return (ToastContent) Enum.valueOf(ToastContent.class, str);
        }

        public ToastContent(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        this.e.LJIIIIZZ().distinctUntilChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 237), 135));
        this.e.LJIILIIL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 238), 135));
        if (this.b.isAnchor()) {
            this.e.LJIILL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 239), 135));
            this.e.LIZLLL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, ReportExperiment.MASK_REPORT), 135));
            this.e.LJIILLIIL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 241), 135));
            this.c.LIZIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 242), 135));
        }
    }

    public final void LJFF(C1148680ft9 c1148680ft9) {
        c1148680ft9.LIZIZ(this.a.getRevLinkControlService().LIZLLL());
    }

    public final void LIZ(C1148580fsz c1148580fsz) {
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
    }

    public final void LIZLLL(C1148680ft9 c1148680ft9) {
        String str;
        if (this.b.isAnchor()) {
            str = "anchor";
        } else {
            str = "user";
        }
        c1148680ft9.LIZ("game_user_type", str);
    }

    public final void LIZJ(C1148680ft9 c1148680ft9, String str) {
        String str2;
        C1464930o7E c1464930o7EN30 = this.d.N30(this.b.getDataCenter(), str);
        if (c1464930o7EN30 == null || (str2 = c1464930o7EN30.LIZ.b) == null) {
            str2 = "";
        }
        c1148680ft9.LIZ("game_name", str2);
    }

    public static void LJII(C1148680ft9 c1148680ft9, InterfaceC21087517Xi interfaceC21087517Xi) {
        int size = interfaceC21087517Xi.getPlayers().size();
        int i = 1;
        if (size != 1) {
            i = 2;
            if (size != 2) {
                i = -interfaceC21087517Xi.getPlayers().size();
            }
        }
        c1148680ft9.LIZ("record_type", String.valueOf(i));
    }

    public final void LIZIZ(C1148680ft9 c1148680ft9, InterfaceC21087517Xi interfaceC21087517Xi) {
        Boolean boolValueOf;
        String str;
        C21089217Xz creator = interfaceC21087517Xi.getCreator();
        if (creator != null) {
            boolValueOf = Boolean.valueOf(Long.valueOf(creator.LIZ).equals(Long.valueOf(this.b.k6().getId())));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str = "self_start";
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            str = "invited";
        } else if (boolValueOf == null) {
            str = "unknown";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        c1148680ft9.LIZ("game_anchor_type", str);
    }

    public final void LJIIIIZZ(String appId, long j, ToastContent toastContent) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        C1148580fsz c1148580fsz = new C1148580fsz();
        LIZ(c1148580fsz);
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        LJFF(c1148680ft9);
        c1148680ft9.LIZ("game_app_id", appId);
        LIZJ(c1148680ft9, appId);
        c1148680ft9.LIZ("tool_recording_id", String.valueOf(j));
        c1148680ft9.LIZ("toast_content", toastContent.getValue());
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_live_game_record_tool_inviting_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public ScoreboardEventTracker(ILinkService linkService, InterfaceC1642330sjM roomDataService, InterfaceC21088917Xw matchManager, InterfaceC21088717Xu gameService, C17Y0 repository) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(matchManager, "matchManager");
        Intrinsics.checkNotNullParameter(gameService, "gameService");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = linkService;
        this.b = roomDataService;
        this.c = matchManager;
        this.d = gameService;
        this.e = repository;
    }
}
