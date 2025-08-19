package Y;

import X.C0MWV;
import X.C1708980uSr;
import X.C1746720vRj;
import X.C580930Mjg;
import X.InterfaceC1702180uHt;
import X.InterfaceC581950MlK;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamDotSpanAppender;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class AActionS594S0100000_34 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public static final void run$3(AActionS594S0100000_34 aActionS594S0100000_34) {
        List<String> list = StreamRepository.LIZLLL;
        StreamRepository.LIZ(((ImStreamProcessor) aActionS594S0100000_34.l0).LIZ);
    }

    public static final void run$4(AActionS594S0100000_34 aActionS594S0100000_34) {
        List<String> list = StreamRepository.LIZLLL;
        StreamRepository.LIZ(((C1746720vRj) aActionS594S0100000_34.l0).LIZ);
    }

    public static final void run$5(AActionS594S0100000_34 aActionS594S0100000_34) {
        Function0 function0 = (Function0) aActionS594S0100000_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$1(AActionS594S0100000_34 aActionS594S0100000_34) {
        IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream onDispose,taskId=");
        sb.append(((AITextStreamCellUI) aActionS594S0100000_34.l0).taskId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static final void run$0(AActionS594S0100000_34 aActionS594S0100000_34) {
        C0MWV c0mwv;
        IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream finished ");
        sb.append(((AITextStreamCellUI) aActionS594S0100000_34.l0).taskId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((AITextStreamCellUI) aActionS594S0100000_34.l0).getTextUpdateDelegate().LIZIZ();
        ((AITextStreamCellUI) aActionS594S0100000_34.l0).tryDisturbedlocal();
        AITextStreamCellUI aITextStreamCellUI = (AITextStreamCellUI) aActionS594S0100000_34.l0;
        aITextStreamCellUI.uiStreamFinished = true;
        CellInteract cellInteractLIZ = aITextStreamCellUI.getMHolderContext().LIZ();
        if ((cellInteractLIZ instanceof C0MWV) && (c0mwv = (C0MWV) cellInteractLIZ) != null) {
            c0mwv.P = true;
        }
        Disposable disposable = ((AITextStreamCellUI) aActionS594S0100000_34.l0).disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        AITextStreamCellUI aITextStreamCellUI2 = (AITextStreamCellUI) aActionS594S0100000_34.l0;
        aITextStreamCellUI2.disposable = null;
        StateHelper stateHelper = StateHelper.LIZ;
        InterfaceC581950MlK mHolderContext = aITextStreamCellUI2.getMHolderContext();
        stateHelper.getClass();
        StateHelper.LIZ(mHolderContext);
        final AITextStreamCellUI aITextStreamCellUI3 = (AITextStreamCellUI) aActionS594S0100000_34.l0;
        C580930Mjg.LIZJ(new Runnable() { // from class: X.0uQn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ListLogicApi chatListLogicApi;
                ListLogicApi chatListLogicApi2;
                ListLogicApi chatListLogicApi3 = aITextStreamCellUI3.getChatListLogicApi();
                if (chatListLogicApi3 != null && chatListLogicApi3.getInBottom() && (((chatListLogicApi = aITextStreamCellUI3.getChatListLogicApi()) == null || !chatListLogicApi.longClickWindowsIsShowing()) && (chatListLogicApi2 = aITextStreamCellUI3.getChatListLogicApi()) != null)) {
                    chatListLogicApi2.scrollToBottom("stream", true, null, -1);
                }
                StateHelper stateHelper2 = StateHelper.LIZ;
                InterfaceC581950MlK mHolderContext2 = aITextStreamCellUI3.getMHolderContext();
                stateHelper2.getClass();
                StateHelper.LIZ(mHolderContext2);
            }
        }, 200L);
    }

    public static final void run$2(AActionS594S0100000_34 aActionS594S0100000_34) {
        CharSequence text;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream finished ");
        sb.append(((AITextStreamViewHolder) aActionS594S0100000_34.l0).W4);
        IMLog.i(StringBuilderCache.release(sb));
        AITextStreamViewHolder aITextStreamViewHolder = (AITextStreamViewHolder) aActionS594S0100000_34.l0;
        IMMsgTextView iMMsgTextView = aITextStreamViewHolder.O4;
        if (iMMsgTextView != null) {
            StreamDotSpanAppender streamDotSpanAppenderS4 = aITextStreamViewHolder.s4();
            IMMsgTextView iMMsgTextView2 = ((AITextStreamViewHolder) aActionS594S0100000_34.l0).O4;
            if (iMMsgTextView2 != null) {
                text = iMMsgTextView2.getText();
            } else {
                text = null;
            }
            iMMsgTextView.setText(streamDotSpanAppenderS4.LIZIZ(text));
        }
        ((AITextStreamViewHolder) aActionS594S0100000_34.l0).v4();
        ((AITextStreamViewHolder) aActionS594S0100000_34.l0).s4().LIZLLL();
        AITextStreamViewHolder aITextStreamViewHolder2 = (AITextStreamViewHolder) aActionS594S0100000_34.l0;
        aITextStreamViewHolder2.X4 = true;
        Message message = aITextStreamViewHolder2.Y4;
        if (message != null) {
            C1708980uSr.LJIILLIIL(message, true);
        }
        Disposable disposable = ((AITextStreamViewHolder) aActionS594S0100000_34.l0).V4;
        if (disposable != null) {
            disposable.dispose();
        }
        AITextStreamViewHolder aITextStreamViewHolder3 = (AITextStreamViewHolder) aActionS594S0100000_34.l0;
        aITextStreamViewHolder3.V4 = null;
        InterfaceC1702180uHt interfaceC1702180uHt = aITextStreamViewHolder3.K4;
        if (interfaceC1702180uHt != null) {
            interfaceC1702180uHt.LIZIZ(aITextStreamViewHolder3.Z2());
        }
        final AITextStreamViewHolder aITextStreamViewHolder4 = (AITextStreamViewHolder) aActionS594S0100000_34.l0;
        C580930Mjg.LIZJ(new Runnable() { // from class: X.0uOQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ListLogicApi listLogicApi = aITextStreamViewHolder4.L0;
                if (listLogicApi != null && listLogicApi.getInBottom() && !aITextStreamViewHolder4.L0.longClickWindowsIsShowing()) {
                    aITextStreamViewHolder4.L0.scrollToBottom("stream", true, null, -1);
                }
                AITextStreamViewHolder aITextStreamViewHolder5 = aITextStreamViewHolder4;
                InterfaceC1702180uHt interfaceC1702180uHt2 = aITextStreamViewHolder5.K4;
                if (interfaceC1702180uHt2 != null) {
                    interfaceC1702180uHt2.LIZIZ(aITextStreamViewHolder5.Z2());
                }
            }
        }, 200L);
    }

    public AActionS594S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
