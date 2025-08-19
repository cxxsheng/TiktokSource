package Y;

import X.AbstractC2284181EMb;
import X.AbstractC2284191EMc;
import X.C1589310rLq;
import X.C1589490rM8;
import X.InterfaceC1595970rWa;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.model.GetCommentControlMessageResponse;
import com.bytedance.android.livesdk.interactivity.item.CommentProtectModeItem;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AObserverS262S0100000_32 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public AObserverS262S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS262S0100000_32 aObserverS262S0100000_32, Object obj) {
        AbstractC2284191EMc abstractC2284191EMc = (AbstractC2284191EMc) aObserverS262S0100000_32.l0;
        abstractC2284191EMc.getClass();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            ImageLoader.LJIL(abstractC2284191EMc.getContext(), (ImageModel) it.next());
        }
    }

    public static final void onChanged$1(AObserverS262S0100000_32 aObserverS262S0100000_32, Object obj) {
        List<? extends IText> list = ((GetCommentControlMessageResponse) obj).b;
        if (list != null) {
            final CommentProtectModeItem commentProtectModeItem = (CommentProtectModeItem) aObserverS262S0100000_32.l0;
            IText iText = list.get(0);
            if (iText != null) {
                LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(iText, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: X.0r36
                    @Override // X.InterfaceC1595970rWa
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1595970rWa
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        if (rendResult.LIZ != null) {
                            TextView textView = commentProtectModeItem.LJIIIIZZ;
                            if (textView != null) {
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                            TextView textView2 = commentProtectModeItem.LJIIIIZZ;
                            if (textView2 != null) {
                                textView2.setText(rendResult.LIZ);
                                return;
                            }
                            return;
                        }
                        TextView textView3 = commentProtectModeItem.LJIIIIZZ;
                        if (textView3 == null) {
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(textView3);
                    }
                });
            }
        }
    }

    public static final void onChanged$3(AObserverS262S0100000_32 aObserverS262S0100000_32, Object obj) {
        AbstractC2284181EMb abstractC2284181EMb = (AbstractC2284181EMb) aObserverS262S0100000_32.l0;
        abstractC2284181EMb.getClass();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            ImageLoader.LJIL(abstractC2284181EMb.getContext(), (ImageModel) it.next());
        }
    }

    public static final void onChanged$2(AObserverS262S0100000_32 aObserverS262S0100000_32, Object obj) {
        List<? extends IText> list = ((GetCommentControlMessageResponse) obj).b;
        if (list != null) {
            final CommentProtectModeItem commentProtectModeItem = (CommentProtectModeItem) aObserverS262S0100000_32.l0;
            IText iText = list.get(0);
            if (iText != null) {
                LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(iText, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: X.0r38
                    @Override // X.InterfaceC1595970rWa
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1595970rWa
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        if (rendResult.LIZ != null) {
                            TextView textView = commentProtectModeItem.LJIIJJI;
                            if (textView != null) {
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                            TextView textView2 = commentProtectModeItem.LJIIJJI;
                            if (textView2 != null) {
                                textView2.setText(rendResult.LIZ);
                                return;
                            }
                            return;
                        }
                        TextView textView3 = commentProtectModeItem.LJIIJJI;
                        if (textView3 == null) {
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(textView3);
                    }
                });
            }
            IText iText2 = list.get(1);
            if (iText2 != null) {
                LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(iText2, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: X.0r3A
                    @Override // X.InterfaceC1595970rWa
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1595970rWa
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        if (rendResult.LIZ != null) {
                            TextView textView = commentProtectModeItem.LJIIL;
                            if (textView != null) {
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                            TextView textView2 = commentProtectModeItem.LJIIL;
                            if (textView2 != null) {
                                textView2.setText(rendResult.LIZ);
                            }
                            CommentProtectModeItem commentProtectModeItem2 = commentProtectModeItem;
                            TextView textView3 = commentProtectModeItem2.LJIIL;
                            if (textView3 != null) {
                                commentProtectModeItem2.LJII(textView3);
                                return;
                            }
                            return;
                        }
                        TextView textView4 = commentProtectModeItem.LJIIL;
                        if (textView4 == null) {
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(textView4);
                    }
                });
            }
            IText iText3 = list.get(2);
            if (iText3 != null) {
                LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(iText3, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: X.0r3C
                    @Override // X.InterfaceC1595970rWa
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1595970rWa
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        if (rendResult.LIZ != null) {
                            TextView textView = commentProtectModeItem.LJIILIIL;
                            if (textView != null) {
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                            TextView textView2 = commentProtectModeItem.LJIILIIL;
                            if (textView2 != null) {
                                textView2.setText(rendResult.LIZ);
                            }
                            CommentProtectModeItem commentProtectModeItem2 = commentProtectModeItem;
                            TextView textView3 = commentProtectModeItem2.LJIILIIL;
                            if (textView3 != null) {
                                commentProtectModeItem2.LJII(textView3);
                                return;
                            }
                            return;
                        }
                        TextView textView4 = commentProtectModeItem.LJIILIIL;
                        if (textView4 == null) {
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(textView4);
                    }
                });
            }
            IText iText4 = list.get(3);
            if (iText4 != null) {
                LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(iText4, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: X.0r3E
                    @Override // X.InterfaceC1595970rWa
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1595970rWa
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        if (rendResult.LIZ != null) {
                            TextView textView = commentProtectModeItem.LJIILJJIL;
                            if (textView != null) {
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                            TextView textView2 = commentProtectModeItem.LJIILJJIL;
                            if (textView2 != null) {
                                textView2.setText(rendResult.LIZ);
                                return;
                            }
                            return;
                        }
                        TextView textView3 = commentProtectModeItem.LJIILJJIL;
                        if (textView3 == null) {
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(textView3);
                    }
                });
            }
        }
    }
}
