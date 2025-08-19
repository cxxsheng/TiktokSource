package Y;

import X.C1034180cuT;
import X.C10RI;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.model.CardEntiesInfo;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS54S0201000_24 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS54S0201000_24 aCListenerS54S0201000_24, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("service_name", ((CardEntry) aCListenerS54S0201000_24.l0).title);
        StringBuilder sb = new StringBuilder();
        sb.append(((ArrayList) ((CardEntryManager) aCListenerS54S0201000_24.l1).d).size());
        sb.append('-');
        sb.append(aCListenerS54S0201000_24.i2 + 1);
        eventMapBuilderNewBuilder.appendParam("service_index", sb.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_remove_homepage_expand_service", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager$showLongClickToast$2$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$0(ACListenerS54S0201000_24 aCListenerS54S0201000_24, DialogInterface dialogInterface, int i) {
        List<CardEntry> listEmptyList;
        List<Integer> list;
        ((CardEntryManager) aCListenerS54S0201000_24.l0).h = Integer.valueOf(aCListenerS54S0201000_24.i2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("service_name", ((CardEntry) aCListenerS54S0201000_24.l1).title);
        StringBuilder sb = new StringBuilder();
        sb.append(((ArrayList) ((CardEntryManager) aCListenerS54S0201000_24.l0).d).size());
        sb.append('-');
        sb.append(aCListenerS54S0201000_24.i2 + 1);
        eventMapBuilderNewBuilder.appendParam("service_index", sb.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_remove_homepage_expand_service", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager$showLongClickToast$2$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        CardEntryManager cardEntryManager = (CardEntryManager) aCListenerS54S0201000_24.l0;
        CardEntry cardEntry = (CardEntry) aCListenerS54S0201000_24.l1;
        cardEntryManager.getClass();
        int i2 = cardEntry.type;
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNull(curUser);
        CardEntiesInfo cardEntiesInfo = curUser.cardEntriesInfo;
        if (cardEntiesInfo != null && (list = cardEntiesInfo.displayCardIds) != null) {
            ((ArrayList) cardEntryManager.f).clear();
            ((ArrayList) cardEntryManager.f).addAll(list);
        }
        ((ArrayList) cardEntryManager.f).remove(Integer.valueOf(i2));
        CardEntiesInfo cardEntiesInfo2 = curUser.cardEntriesInfo;
        if (cardEntiesInfo2 == null || (listEmptyList = cardEntiesInfo2.cardEntries) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        cardEntryManager.g.bindView(cardEntryManager);
        cardEntryManager.g.updateCardEntries(C1034180cuT.LIZ(C10RI.LIZJ(listEmptyList, cardEntryManager.f)), C1034180cuT.LIZ(C10RI.LIZLLL(listEmptyList, cardEntryManager.f)));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS54S0201000_24(int r2, com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager r3, com.ss.android.ugc.aweme.profile.model.CardEntry r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.l0 = r4
            r0.l1 = r3
            r0.i2 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.i2 = r2
            r0.l1 = r4
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0201000_24.<init>(int, com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager, com.ss.android.ugc.aweme.profile.model.CardEntry, int):void");
    }
}
