package X;

import X.C791730Uuu;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1208900hSH<S, T, C extends C791730Uuu> extends BaseAiComponentPresenter<S, T> {
    public final C e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1208900hSH(InterfaceC1208750hS2<S, T> modelProvider, C config) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = config;
    }
}
