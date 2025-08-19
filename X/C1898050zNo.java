package X;

import android.app.Activity;
import android.widget.TextView;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterGenerateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterNonBlock2StepView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898050zNo extends LogicComponent<InterfaceC548090LUu> implements InterfaceC680210QfQ, InterfaceC548090LUu {
    public final ObjectContainer a;
    public final ChapterGenerateScene b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC548090LUu
    public final void Bw() {
        this.b.LLLII();
    }

    @Override // X.InterfaceC548090LUu
    public final void Ck1() {
        this.b.Ck1();
    }

    @Override // X.InterfaceC548090LUu
    public final void Yw() {
        this.b.LLLFF();
    }

    @Override // X.InterfaceC548090LUu
    public final void sL() {
        this.b.LLJLIL();
    }

    @Override // X.InterfaceC548090LUu
    public final void Gi() {
        ChapterGenerateScene chapterGenerateScene = this.b;
        chapterGenerateScene.y = true;
        chapterGenerateScene.LLLIILIL("generating");
        if (SyncSmartChapterNonBlockExperiment.LIZIZ()) {
            chapterGenerateScene.LLLIIIIL();
            return;
        }
        String value = GenerateSmartChapterWithFlowHelper.LJJIJ.getValue();
        if (value == null) {
            return;
        }
        int iHashCode = value.hashCode();
        if (iHashCode != 305703154) {
            if (iHashCode != 406851143) {
                if (iHashCode != 1032701634 || !value.equals("fail_not_support")) {
                    return;
                }
                chapterGenerateScene.LLLII();
                return;
            }
            if (!value.equals("fail_retry")) {
                return;
            }
            chapterGenerateScene.LLLFF();
            return;
        }
        if (!value.equals("generating")) {
            return;
        }
        chapterGenerateScene.LLLIIIIL();
    }

    @Override // X.InterfaceC548090LUu
    public final void T1(int i) {
        this.b.LLLILZ(i);
    }

    @Override // X.InterfaceC548090LUu
    public final void OP0(int i) {
        ChapterGenerateScene chapterGenerateScene = this.b;
        if (i != chapterGenerateScene.A) {
            if (SyncSmartChapterNonBlockExperiment.LIZLLL() && SyncSmartChapterNonBlockExperiment.LIZLLL()) {
                String string = null;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            TextView textView = chapterGenerateScene.f12421m;
                            if (textView != null) {
                                textView.setText("3/3");
                            }
                            TextView textView2 = chapterGenerateScene.n;
                            if (textView2 != null) {
                                Activity activity = chapterGenerateScene.getActivity();
                                if (activity != null) {
                                    string = activity.getString(R.string.__res_0x7f1111c0);
                                }
                                textView2.setText(string);
                            }
                        }
                    } else {
                        TextView textView3 = chapterGenerateScene.f12421m;
                        if (textView3 != null) {
                            textView3.setText("2/3");
                        }
                        TextView textView4 = chapterGenerateScene.n;
                        if (textView4 != null) {
                            Activity activity2 = chapterGenerateScene.getActivity();
                            if (activity2 != null) {
                                string = activity2.getString(R.string.__res_0x7f1111bf);
                            }
                            textView4.setText(string);
                        }
                    }
                } else {
                    TextView textView5 = chapterGenerateScene.f12421m;
                    if (textView5 != null) {
                        textView5.setText("1/3");
                    }
                    TextView textView6 = chapterGenerateScene.n;
                    if (textView6 != null) {
                        Activity activity3 = chapterGenerateScene.getActivity();
                        if (activity3 != null) {
                            string = activity3.getString(R.string.__res_0x7f1111be);
                        }
                        textView6.setText(string);
                    }
                }
            }
            if (SyncSmartChapterNonBlockExperiment.LJ() && SyncSmartChapterNonBlockExperiment.LJ()) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ChapterNonBlock2StepView chapterNonBlock2StepView = chapterGenerateScene.v;
                            if (chapterNonBlock2StepView != null) {
                                chapterNonBlock2StepView.setState(2);
                            }
                            ChapterNonBlock2StepView chapterNonBlock2StepView2 = chapterGenerateScene.w;
                            if (chapterNonBlock2StepView2 != null) {
                                chapterNonBlock2StepView2.setState(2);
                            }
                            ChapterNonBlock2StepView chapterNonBlock2StepView3 = chapterGenerateScene.x;
                            if (chapterNonBlock2StepView3 != null) {
                                chapterNonBlock2StepView3.setState(1);
                            }
                        }
                    } else {
                        ChapterNonBlock2StepView chapterNonBlock2StepView4 = chapterGenerateScene.v;
                        if (chapterNonBlock2StepView4 != null) {
                            chapterNonBlock2StepView4.setState(2);
                        }
                        ChapterNonBlock2StepView chapterNonBlock2StepView5 = chapterGenerateScene.w;
                        if (chapterNonBlock2StepView5 != null) {
                            chapterNonBlock2StepView5.setState(1);
                        }
                        ChapterNonBlock2StepView chapterNonBlock2StepView6 = chapterGenerateScene.x;
                        if (chapterNonBlock2StepView6 != null) {
                            chapterNonBlock2StepView6.setState(0);
                        }
                    }
                } else {
                    ChapterNonBlock2StepView chapterNonBlock2StepView7 = chapterGenerateScene.v;
                    if (chapterNonBlock2StepView7 != null) {
                        chapterNonBlock2StepView7.setState(1);
                    }
                    ChapterNonBlock2StepView chapterNonBlock2StepView8 = chapterGenerateScene.w;
                    if (chapterNonBlock2StepView8 != null) {
                        chapterNonBlock2StepView8.setState(0);
                    }
                    ChapterNonBlock2StepView chapterNonBlock2StepView9 = chapterGenerateScene.x;
                    if (chapterNonBlock2StepView9 != null) {
                        chapterNonBlock2StepView9.setState(0);
                    }
                }
            }
            chapterGenerateScene.A = i;
        }
    }

    public C1898050zNo(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        ChapterGenerateScene chapterGenerateScene = new ChapterGenerateScene(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = chapterGenerateScene;
    }
}
