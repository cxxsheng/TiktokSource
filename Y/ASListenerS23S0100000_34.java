package Y;

import X.AbstractC1739910vGk;
import X.AbstractC1740950vIQ;
import X.C1712830uZ4;
import X.C1712840uZ5;
import X.C1714860ucL;
import X.C1720390ulG;
import X.C1720410ulI;
import X.C1737980vDd;
import X.C1739780vGX;
import X.C1741460vJF;
import X.C1741590vJS;
import X.C580930Mjg;
import X.InterfaceC1731210v2i;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmotionPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.ui.GifRecomReplyAdapter;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.SearchEmojiFragment;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage.GreetMessageCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.SayHelloNewDelegate;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ASListenerS23S0100000_34 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 13:
            case 14:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
            case 7:
            case 8:
            case 10:
            case 11:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$9(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS23S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1714860ucL c1714860ucL = (C1714860ucL) aSListenerS23S0100000_34.l0;
            c1714860ucL.e = true;
            c1714860ucL.LIZ();
        } else {
            C1714860ucL c1714860ucL2 = (C1714860ucL) aSListenerS23S0100000_34.l0;
            c1714860ucL2.e = false;
            C580930Mjg.LIZ(c1714860ucL2.g);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            KeyboardUtils.dismissKeyboard(((DiscoverEmoticonFragment) aSListenerS23S0100000_34.l0).getView());
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            KeyboardUtils.dismissKeyboard(((SearchEmojiFragment) aSListenerS23S0100000_34.l0).getView());
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            SelfEmotionPage selfEmotionPage = (SelfEmotionPage) aSListenerS23S0100000_34.l0;
            if (selfEmotionPage.LJJI) {
                if (((SelfPageVM) selfEmotionPage.LIZIZ).LJIILJJIL) {
                    selfEmotionPage.LJJIJIIJI("slide_up");
                }
                ((SelfEmotionPage) aSListenerS23S0100000_34.l0).LJJI = false;
            } else {
                if (!selfEmotionPage.LJJIFFI) {
                    return;
                }
                if (((SelfPageVM) selfEmotionPage.LIZIZ).LJIILJJIL) {
                    selfEmotionPage.LJJIJIIJI("slide_down");
                }
                ((SelfEmotionPage) aSListenerS23S0100000_34.l0).LJJIFFI = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$2(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1720410ulI c1720410ulI = (C1720410ulI) ((ImportantMsgTipsUINew) aSListenerS23S0100000_34.l0).getUiState().getValue();
        if ((c1720410ulI == null || c1720410ulI.a) && i == 0) {
            ((ImportantMsgTipsLogicNew) ((ImportantMsgTipsUINew) aSListenerS23S0100000_34.l0).getLogic()).onScrollStateChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$3(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1720390ulG c1720390ulG = (C1720390ulG) ((ThreadMsgAnchorUI) aSListenerS23S0100000_34.l0).getUiState().getValue();
        if (c1720390ulG != null && c1720390ulG.a && i == 0) {
            ((ThreadMsgAnchorLogic) ((ThreadMsgAnchorUI) aSListenerS23S0100000_34.l0).getLogic()).highLightMsgAndUpdateData(false);
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                C1737980vDd c1737980vDd = (C1737980vDd) aSListenerS23S0100000_34.l0;
                if (!c1737980vDd.LJII) {
                    c1737980vDd.LIZIZ();
                    return;
                }
                return;
            }
            C1737980vDd c1737980vDd2 = (C1737980vDd) aSListenerS23S0100000_34.l0;
            if (c1737980vDd2.LJII) {
                return;
            }
            c1737980vDd2.LIZIZ();
            return;
        }
        ((C1737980vDd) aSListenerS23S0100000_34.l0).LIZJ();
    }

    public static final void onScrollStateChanged$6(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = (ChatRoomScrollTaskServiceLogic) aSListenerS23S0100000_34.l0;
            chatRoomScrollTaskServiceLogic.e = false;
            Iterator<InterfaceC1731210v2i> it = chatRoomScrollTaskServiceLogic.d.iterator();
            while (it.hasNext()) {
                it.next().execute();
            }
            return;
        }
        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic2 = (ChatRoomScrollTaskServiceLogic) aSListenerS23S0100000_34.l0;
        chatRoomScrollTaskServiceLogic2.e = true;
        Iterator<InterfaceC1731210v2i> it2 = chatRoomScrollTaskServiceLogic2.d.iterator();
        while (it2.hasNext()) {
            it2.next().pause();
        }
    }

    public static final void onScrolled$0(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 > 0) {
            ((SelfEmotionPage) aSListenerS23S0100000_34.l0).LJJI = true;
        } else {
            if (i2 >= 0) {
                return;
            }
            ((SelfEmotionPage) aSListenerS23S0100000_34.l0).LJJIFFI = true;
        }
    }

    public static final void onScrolled$5(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        C1712840uZ5 c1712840uZ5 = (C1712840uZ5) aSListenerS23S0100000_34.l0;
        if (iFindLastVisibleItemPosition > c1712840uZ5.LJIIJJI) {
            c1712840uZ5.LJIIJJI = iFindLastVisibleItemPosition;
        }
    }

    public static final void onScrolled$6(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iAbs = Math.abs(i2);
        UnreadTipsLogicNew unreadTipsLogicNew = (UnreadTipsLogicNew) aSListenerS23S0100000_34.l0;
        if (iAbs > unreadTipsLogicNew.dp2) {
            unreadTipsLogicNew.checkRemainUnreadMsgCount();
        }
    }

    public static final void onScrolled$7(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        GreetMessageCellUI greetMessageCellUI = (GreetMessageCellUI) aSListenerS23S0100000_34.l0;
        if (iFindLastVisibleItemPosition > greetMessageCellUI.maxVisiblePos) {
            greetMessageCellUI.maxVisiblePos = iFindLastVisibleItemPosition;
        }
    }

    public static final void onScrolled$8(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        C1712830uZ4 c1712830uZ4 = (C1712830uZ4) aSListenerS23S0100000_34.l0;
        if (iFindLastVisibleItemPosition > c1712830uZ4.U4) {
            c1712830uZ4.U4 = iFindLastVisibleItemPosition;
        }
    }

    public static final void onScrolled$9(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        SayHelloNewDelegate sayHelloNewDelegate = (SayHelloNewDelegate) aSListenerS23S0100000_34.l0;
        if (iFindLastVisibleItemPosition > sayHelloNewDelegate.LJIIJJI) {
            sayHelloNewDelegate.LJIIJJI = iFindLastVisibleItemPosition;
        }
    }

    public static final void onScrolled$2(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        List<Emoji> list;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        if (!SelfEmojiDataRepository.c && (list = ((C1741590vJS) aSListenerS23S0100000_34.l0).d) != null && iFindLastVisibleItemPosition >= ((ArrayList) list).size() - 12) {
            SelfEmojiDataRepository.LJIIIIZZ(true);
        }
    }

    public static final void onScrolled$3(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            AutoEmojiAdapter autoEmojiAdapter = (AutoEmojiAdapter) aSListenerS23S0100000_34.l0;
            if (iFindLastVisibleItemPosition > autoEmojiAdapter.g) {
                autoEmojiAdapter.g = iFindLastVisibleItemPosition;
            }
            if (autoEmojiAdapter.c && iFindLastVisibleItemPosition >= autoEmojiAdapter.getData().size() - 4 && (function0 = ((AutoEmojiAdapter) aSListenerS23S0100000_34.l0).a) != null) {
                function0.invoke();
            }
        }
    }

    public static final void onScrolled$4(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            GifRecomReplyAdapter gifRecomReplyAdapter = (GifRecomReplyAdapter) aSListenerS23S0100000_34.l0;
            if (iFindLastVisibleItemPosition > gifRecomReplyAdapter.f) {
                gifRecomReplyAdapter.f = iFindLastVisibleItemPosition;
            }
            if (gifRecomReplyAdapter.c && iFindLastVisibleItemPosition >= gifRecomReplyAdapter.getData().size() - 4 && (function0 = ((GifRecomReplyAdapter) aSListenerS23S0100000_34.l0).a) != null) {
                function0.invoke();
            }
        }
    }

    public static final void onScrolled$1(ASListenerS23S0100000_34 aSListenerS23S0100000_34, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof WrapGridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            AbstractC1739910vGk abstractC1739910vGk = ((C1739780vGX) aSListenerS23S0100000_34.l0).z;
            Intrinsics.checkNotNull(abstractC1739910vGk, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM");
            boolean z = abstractC1739910vGk.LIZIZ instanceof C1741460vJF;
            if (abstractC1739910vGk.LJFF.getValue().LIZIZ != null && iFindLastVisibleItemPosition >= r0.size() - 12) {
                AbstractC1740950vIQ abstractC1740950vIQ = abstractC1739910vGk.LIZIZ;
                if ((abstractC1740950vIQ instanceof C1741460vJF) && abstractC1740950vIQ != null) {
                    SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                    SelfEmojiDataRepository.LJIIIIZZ(true);
                }
            }
        }
    }
}
