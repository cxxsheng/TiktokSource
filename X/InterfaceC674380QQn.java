package X;

import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.MusicInfo;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0QQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC674380QQn {
    void LIZ(Asset asset, Function0<? extends List<? extends Asset>> function0);

    OneKeySchedulerImpl.OneKeyTemplateTaskImpl LIZIZ(List list, MusicInfo musicInfo, C757330TgW c757330TgW);

    void cancelAll();

    void cancelPreload(String str);
}
