package com.bytedance.android.livesdk.chatroom.reserve;

import X.C04YA;
import X.C940750aTm;
import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.utility.ServiceLookup;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.feed.services.AppointmentService")
/* loaded from: classes16.dex */
public interface IAppointmentService extends IService {
    public static final C940750aTm Companion = new Object() { // from class: X.0aTm
    };

    C04YA createAppointmentListFragment();

    void logAppointmentPageShow(FeedItem feedItem, String str);

    void logAppointmentShow(FeedItem feedItem, String str, String str2, Long l);

    void logClickReserve(String str, FeedItem feedItem, String str2, Long l, String str3);

    void openLive(Long l, String str, Integer num, FeedItem feedItem, Appointment appointment, Context context, String str2);

    void openVideo(Map<Long, ? extends Appointment.LiveFragments> map, Context context, FeedItem feedItem, String str, Appointment appointment);

    void reserve(Boolean bool, Context context, Integer num, TextView textView, FeedItem feedItem, Appointment appointment, String str, CompositeDisposable compositeDisposable);
}
