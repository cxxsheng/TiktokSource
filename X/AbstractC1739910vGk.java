package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0vGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1739910vGk implements IEmojiType {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final EmoticonPanelVM LIZ;
    public AbstractC1740950vIQ LIZIZ;
    public final EmojiChooseParams LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final MutableStateFlow<C1739970vGq> LJFF;
    public final MutableLiveData<Boolean> LJI;
    public Integer LJII;
    public boolean LJIIIIZZ;
    public C1739790vGY LJIIIZ;
    public final Observer<BreakPointUpdate> LJIIJ;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public Emoji LIZLLL() {
        return null;
    }

    public void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
    }

    public void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
    }

    public void LJIILL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public long getResourceId() {
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public String LIZJ() {
        return String.valueOf(LIZIZ());
    }

    public void LJIIIZ() {
        this.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, CollectionsKt__CollectionsKt.emptyList()));
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LIZLLL();
        }
        this.LIZIZ = null;
        if (PlatformAbility.LIZIZ.getPad().LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<BreakPointUpdate> observer = this.LJIIJ;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJ(observer);
        }
    }

    public final List<BaseEmoji> LJIILIIL(List<? extends Emoji> list) {
        String language;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(8);
        Locale currentLocale = LocaleBusinessUtils.getCurrentLocale();
        if (currentLocale == null || (language = currentLocale.getLanguage()) == null) {
            language = "";
        }
        for (Emoji emoji : list) {
            if (emoji != null) {
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZJ = C1739600vGF.LIZJ(emoji, language);
                baseEmoji.LIZLLL = emoji;
                LJI(baseEmoji);
                arrayList.add(baseEmoji);
            }
        }
        return arrayList;
    }

    public BaseEmoji LJII(int i, C1739790vGY c1739790vGY) {
        List<T> list;
        List<T> list2;
        if (c1739790vGY == null || (list = c1739790vGY.mItems) == 0) {
            return null;
        }
        int size = list.size();
        if (i < 0 || i >= size || (list2 = c1739790vGY.mItems) == 0) {
            return null;
        }
        return (BaseEmoji) list2.get(i);
    }

    public final void LJIIL(boolean z, C1739790vGY c1739790vGY) {
        boolean zIsComputingLayout;
        if (c1739790vGY != null) {
            RecyclerView recyclerView = c1739790vGY.B;
            if (recyclerView != null) {
                zIsComputingLayout = recyclerView.isComputingLayout();
            } else {
                zIsComputingLayout = false;
                if (c1739790vGY == null) {
                    return;
                }
            }
            RecyclerView recyclerView2 = c1739790vGY.B;
            if (recyclerView2 != null && recyclerView2.getScrollState() == 0 && !zIsComputingLayout) {
                this.LIZ.LJIILL.setValue(Boolean.valueOf(!z));
                if (c1739790vGY != null) {
                    RecyclerView recyclerView3 = c1739790vGY.B;
                    if (recyclerView3 != null) {
                        recyclerView3.setNestedScrollingEnabled(z);
                    }
                    RecyclerView recyclerView4 = c1739790vGY.B;
                    if (recyclerView4 != null) {
                        recyclerView4.setLayoutFrozen(!z);
                    }
                }
                this.LJIIIIZZ = !z;
            }
        }
    }

    public AbstractC1739910vGk(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LIZ = panelVM;
        this.LIZIZ = abstractC1740950vIQ;
        this.LIZJ = panelVM.LIZIZ;
        this.LIZLLL = 4;
        this.LJFF = StateFlowKt.MutableStateFlow(new C1739970vGq(C1740490vHg.LIZ, CollectionsKt__CollectionsKt.emptyList()));
        this.LJI = new MutableLiveData<>();
        if (PlatformAbility.LIZIZ.getPad().LIZ()) {
            BreakPointConfig breakPointConfig = new BreakPointConfig(panelVM.LIZ);
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0vGp
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    this.a.LIZ.LJIIIIZZ.tryEmit(Boolean.TRUE);
                }
            };
            duxWindowAdaptManager.getClass();
            this.LJIIJ = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }

    public boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (!emoji.LIZ()) {
            return false;
        }
        LJIIL(false, this.LJIIIZ);
        this.LJII = Integer.valueOf(i);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r19, com.ss.android.ugc.aweme.emoji.base.BaseEmoji r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1739910vGk.LJIIIIZZ(int, com.ss.android.ugc.aweme.emoji.base.BaseEmoji, boolean):void");
    }

    public void LJIIJJI(RemoteImageView view, BaseEmoji emoji, AbstractC1739910vGk emojiType, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        if (emoji.LIZ()) {
            this.LIZ.LJ(view, emoji, emojiType, i);
        }
    }
}
